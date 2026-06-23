package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;
import com.hotel.exception.HotelException;
import com.hotel.exception.RoomNotAvailableException;
import com.hotel.model.Hotel;
import com.hotel.repository.HotelRepository;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class RoomAvailabilityHandler extends AbstractValidationHandler {

    private static final Logger logger = Logger.getLogger(RoomAvailabilityHandler.class.getName());

    
    private final HotelRepository hotelRepository;

    
    public RoomAvailabilityHandler(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    
    @Override
    public void validate(ReservationRequest request) {
        if (request.getHotelId() == null) {
            throw new HotelException("O ID do hotel é obrigatório");
        }

        
        Hotel hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new HotelException("Hotel não encontrado com ID: " + request.getHotelId()));

        
        boolean hasAvailableRoom = hotel.getRooms().stream()
                .anyMatch(room -> room.getType() == request.getRoomType() && room.isAvailable());

        if (!hasAvailableRoom) {
            throw new RoomNotAvailableException(
                    "Não há quartos disponíveis do tipo " + request.getRoomType() + " no hotel " + hotel.getName());
        }

        logger.info("Validação de disponibilidade: OK");

        
        validateNext(request);
    }
}
