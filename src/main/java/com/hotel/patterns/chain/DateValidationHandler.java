package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;
import com.hotel.exception.HotelException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.logging.Logger;


@Component
public class DateValidationHandler extends AbstractValidationHandler {

    private static final Logger logger = Logger.getLogger(DateValidationHandler.class.getName());

    
    @Override
    public void validate(ReservationRequest request) {
        if (request.getCheckIn() == null) {
            throw new HotelException("A data de check-in é obrigatória");
        }

        if (request.getCheckOut() == null) {
            throw new HotelException("A data de check-out é obrigatória");
        }

        if (!request.getCheckIn().isBefore(request.getCheckOut())) {
            throw new HotelException("A data de check-in deve ser anterior à data de check-out");
        }

        if (request.getCheckIn().isBefore(LocalDate.now())) {
            throw new HotelException("A data de check-in não pode ser no passado");
        }

        logger.info("Validação de datas: OK");

        
        validateNext(request);
    }
}
