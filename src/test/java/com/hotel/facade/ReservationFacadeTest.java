package com.hotel.facade;

import com.hotel.dto.ReservationRequest;
import com.hotel.dto.ReservationResponse;
import com.hotel.model.Hotel;
import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.patterns.adapter.PaymentService;
import com.hotel.patterns.chain.DateValidationHandler;
import com.hotel.patterns.chain.PaymentValidationHandler;
import com.hotel.patterns.chain.RoomAvailabilityHandler;
import com.hotel.patterns.facade.ReservationFacade;
import com.hotel.patterns.observer.ReservationEventPublisher;
import com.hotel.patterns.strategy.PricingStrategy;
import com.hotel.patterns.strategy.PricingStrategyFactory;

import com.hotel.repository.HotelRepository;
import com.hotel.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ReservationFacadeTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private PaymentService paymentService;

    @Mock
    private ReservationEventPublisher eventPublisher;

    @Mock
    private PricingStrategyFactory pricingStrategyFactory;

    @Mock
    private PricingStrategy pricingStrategy;

    @Mock
    private DateValidationHandler dateValidationHandler;

    @Mock
    private PaymentValidationHandler paymentValidationHandler;

    @Mock
    private RoomAvailabilityHandler roomAvailabilityHandler;



    @InjectMocks
    private ReservationFacade reservationFacade;

    
    @BeforeEach
    void setUp() {
        
        reservationFacade.setupValidationChain();
    }

    
    @Test
    void testCreateReservation() {
        
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Hotel Sunrise");
        hotel.setCity("São Paulo");

        Room room = new Room();
        room.setId(1L);
        room.setNumber("101");
        room.setType(RoomType.STANDARD);
        room.setPricePerNight(150.00);
        room.setAvailable(true);
        room.setDescription("Quarto Standard Confortável");
        room.setHotel(hotel);

        List<Room> rooms = new ArrayList<>();
        rooms.add(room);
        hotel.setRooms(rooms);

        
        ReservationRequest request = new ReservationRequest();
        request.setHotelId(1L);
        request.setRoomType(RoomType.STANDARD);
        request.setGuestName("João Silva");
        request.setGuestEmail("joao@email.com");
        request.setCheckIn(LocalDate.now().plusDays(5));
        request.setCheckOut(LocalDate.now().plusDays(8));
        request.setPaymentMethod("CREDIT_CARD");
        request.setExtras(List.of("BREAKFAST"));

        

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(pricingStrategyFactory.getStrategy(any(LocalDate.class))).thenReturn(pricingStrategy);
        when(pricingStrategy.calculatePrice(eq(150.00), anyLong(), any(LocalDate.class))).thenReturn(450.00);
        when(paymentService.processPayment(anyString(), anyDouble(), eq("CREDIT_CARD"))).thenReturn(true);

        
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(invocation -> {
            Reservation saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        
        ReservationResponse response = reservationFacade.createReservation(request);

        
        assertNotNull(response, "A resposta não deve ser nula");
        assertNotNull(response.getReservationId(), "O ID da reserva não deve ser nulo");
        assertEquals("João Silva", response.getGuestName(), "O nome do hóspede deve ser João Silva");
        assertEquals("CONFIRMED", response.getStatus(), "O status deve ser CONFIRMED");

        
        verify(reservationRepository).save(any(Reservation.class));

        
        verify(eventPublisher).publishReservationEvent(
                anyString(), eq("João Silva"), eq("joao@email.com"), eq("CONFIRMED"));
    }

    
    @Test
    void testCancelReservation() {
        
        Room room = new Room();
        room.setId(1L);
        room.setNumber("101");
        room.setAvailable(false);

        Reservation reservation = new Reservation();
        reservation.setId(1L);
        reservation.setReservationId("RES-TEST1234");
        reservation.setGuestName("João Silva");
        reservation.setGuestEmail("joao@email.com");
        reservation.setStatus("CONFIRMED");
        reservation.setRoom(room);

        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(invocation -> invocation.getArgument(0));

        
        Reservation cancelled = reservationFacade.cancelReservation(1L);

        
        assertNotNull(cancelled);
        assertEquals("CANCELLED", cancelled.getStatus());
        assertTrue(room.isAvailable(), "O quarto deve ser marcado como disponível");
        verify(reservationRepository).save(reservation);
        verify(eventPublisher).publishReservationEvent("RES-TEST1234", "João Silva", "joao@email.com", "CANCELLED");
    }

    
    @Test
    void testFindReservation() {
        
        Reservation reservation = new Reservation();
        reservation.setId(1L);
        reservation.setReservationId("RES-TEST1234");

        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));

        
        Reservation found = reservationFacade.findReservation(1L);

        
        assertNotNull(found);
        assertEquals("RES-TEST1234", found.getReservationId());
    }
}
