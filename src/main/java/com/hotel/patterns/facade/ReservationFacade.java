package com.hotel.patterns.facade;

import com.hotel.dto.ReservationRequest;
import com.hotel.dto.ReservationResponse;
import com.hotel.exception.HotelException;
import com.hotel.model.Hotel;
import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.patterns.adapter.PaymentService;
import com.hotel.patterns.chain.DateValidationHandler;
import com.hotel.patterns.chain.PaymentValidationHandler;
import com.hotel.patterns.chain.RoomAvailabilityHandler;
import com.hotel.patterns.decorator.BaseReservation;
import com.hotel.patterns.decorator.BreakfastDecorator;
import com.hotel.patterns.decorator.ParkingDecorator;
import com.hotel.patterns.decorator.ReservationDecorator;
import com.hotel.patterns.decorator.SpaDecorator;

import com.hotel.patterns.observer.ReservationEventPublisher;
import com.hotel.patterns.strategy.PricingStrategy;
import com.hotel.patterns.strategy.PricingStrategyFactory;
import com.hotel.repository.HotelRepository;
import com.hotel.repository.ReservationRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;


@Component
public class ReservationFacade {

    private static final Logger logger = Logger.getLogger(ReservationFacade.class.getName());

    


    
    private final DateValidationHandler dateValidationHandler;

    
    private final RoomAvailabilityHandler roomAvailabilityHandler;

    
    private final PaymentValidationHandler paymentValidationHandler;

    
    private final PaymentService paymentService;

    
    private final ReservationEventPublisher eventPublisher;

    
    private final HotelRepository hotelRepository;

    
    private final ReservationRepository reservationRepository;

    
    private final PricingStrategyFactory pricingStrategyFactory;

    
    public ReservationFacade(DateValidationHandler dateValidationHandler,
                             RoomAvailabilityHandler roomAvailabilityHandler,
                             PaymentValidationHandler paymentValidationHandler,
                             PaymentService paymentService,
                             ReservationEventPublisher eventPublisher,
                             HotelRepository hotelRepository,
                             ReservationRepository reservationRepository,
                             PricingStrategyFactory pricingStrategyFactory) {
        this.dateValidationHandler = dateValidationHandler;
        this.roomAvailabilityHandler = roomAvailabilityHandler;
        this.paymentValidationHandler = paymentValidationHandler;
        this.paymentService = paymentService;
        this.eventPublisher = eventPublisher;
        this.hotelRepository = hotelRepository;
        this.reservationRepository = reservationRepository;
        this.pricingStrategyFactory = pricingStrategyFactory;
    }

    
    @PostConstruct
    public void setupValidationChain() {
        dateValidationHandler.setNext(roomAvailabilityHandler);
        roomAvailabilityHandler.setNext(paymentValidationHandler);
        logger.info("Cadeia de validação configurada: Datas → Disponibilidade → Pagamento");
    }

    
    public ReservationResponse createReservation(ReservationRequest request) {
        logger.info("Iniciando processo de reserva para: " + request.getGuestName());

        
        dateValidationHandler.validate(request);

        


        
        Hotel hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new HotelException("Hotel não encontrado com ID: " + request.getHotelId()));

        Room availableRoom = hotel.getRooms().stream()
                .filter(room -> room.getType() == request.getRoomType() && room.isAvailable())
                .findFirst()
                .orElseThrow(() -> new HotelException(
                        "Nenhum quarto disponível do tipo " + request.getRoomType() + " encontrado"));

        
        long numberOfNights = ChronoUnit.DAYS.between(request.getCheckIn(), request.getCheckOut());
        PricingStrategy pricingStrategy = pricingStrategyFactory.getStrategy(request.getCheckIn());
        double calculatedPrice = pricingStrategy.calculatePrice(
                availableRoom.getPricePerNight(), numberOfNights, request.getCheckIn());
        logger.info("Estratégia utilizada: " + pricingStrategy.getStrategyName()
                + " | Noites: " + numberOfNights + " | Preço calculado: R$" + calculatedPrice);

        
        ReservationDecorator decoratedReservation = new BaseReservation(
                calculatedPrice, availableRoom.getDescription());

        List<String> extras = request.getExtras();
        if (extras != null) {
            for (String extra : extras) {
                switch (extra.toUpperCase()) {
                    case "BREAKFAST":
                        decoratedReservation = new BreakfastDecorator(decoratedReservation);
                        break;
                    case "PARKING":
                        decoratedReservation = new ParkingDecorator(decoratedReservation);
                        break;
                    case "SPA":
                        decoratedReservation = new SpaDecorator(decoratedReservation);
                        break;
                    default:
                        logger.warning("Extra desconhecido ignorado: " + extra);
                }
            }
        }

        
        String reservationId = generateReservationId();
        paymentService.processPayment(reservationId, decoratedReservation.getPrice(),
                request.getPaymentMethod());

        
        Reservation reservation = new Reservation();
        reservation.setReservationId(reservationId);
        reservation.setGuestName(request.getGuestName());
        reservation.setGuestEmail(request.getGuestEmail());
        reservation.setCheckIn(request.getCheckIn());
        reservation.setCheckOut(request.getCheckOut());
        reservation.setTotalPrice(decoratedReservation.getPrice());
        reservation.setRoomDescription(decoratedReservation.getDescription());
        reservation.setStatus("CONFIRMED");
        reservation.setRoom(availableRoom);

        availableRoom.setAvailable(false);

        reservationRepository.save(reservation);
        hotelRepository.save(hotel);

        logger.info("Reserva criada com sucesso: " + reservationId
                + " | Preço total: R$" + decoratedReservation.getPrice());

        
        eventPublisher.publishReservationEvent(reservationId, request.getGuestName(),
                request.getGuestEmail(), "CONFIRMED");

        
        return new ReservationResponse(
                reservationId,
                request.getGuestName(),
                decoratedReservation.getDescription(),
                decoratedReservation.getPrice(),
                request.getCheckIn(),
                request.getCheckOut(),
                "CONFIRMED"
        );
    }

    
    public Reservation cancelReservation(Long id) {
        logger.info("Iniciando cancelamento da reserva com ID: " + id);

        
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new HotelException("Reserva não encontrada com ID: " + id));

        
        reservation.setStatus("CANCELLED");

        
        Room room = reservation.getRoom();
        if (room != null) {
            room.setAvailable(true);
        }

        
        reservationRepository.save(reservation);

        logger.info("Reserva cancelada com sucesso: " + reservation.getReservationId());

        
        eventPublisher.publishReservationEvent(reservation.getReservationId(),
                reservation.getGuestName(), reservation.getGuestEmail(), "CANCELLED");

        return reservation;
    }

    
    public Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new HotelException("Reserva não encontrada com ID: " + id));
    }

    
    private String generateReservationId() {
        return "RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
