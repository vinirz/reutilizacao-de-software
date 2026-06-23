package com.hotel.chain;

import com.hotel.dto.ReservationRequest;
import com.hotel.exception.HotelException;
import com.hotel.model.RoomType;
import com.hotel.patterns.chain.DateValidationHandler;
import com.hotel.patterns.chain.PaymentValidationHandler;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;


public class ValidationChainTest {

    @Test
    void testDateValidation_checkInAfterCheckOut() {
        DateValidationHandler handler = new DateValidationHandler();
        
        ReservationRequest request = new ReservationRequest();
        request.setCheckIn(LocalDate.of(2026, 7, 5));
        request.setCheckOut(LocalDate.of(2026, 7, 1));
        
        assertThrows(HotelException.class, () -> handler.validate(request));
    }

    @Test
    void testDateValidation_pastDate() {
        DateValidationHandler handler = new DateValidationHandler();
        
        ReservationRequest request = new ReservationRequest();
        request.setCheckIn(LocalDate.of(2020, 1, 1));
        request.setCheckOut(LocalDate.of(2020, 1, 5));
        
        assertThrows(HotelException.class, () -> handler.validate(request));
    }

    @Test
    void testDateValidation_validDates() {
        DateValidationHandler handler = new DateValidationHandler();
        
        ReservationRequest request = new ReservationRequest();
        request.setCheckIn(LocalDate.of(2026, 12, 1));
        request.setCheckOut(LocalDate.of(2026, 12, 5));
        
        
        assertDoesNotThrow(() -> handler.validate(request));
    }

    @Test
    void testPaymentValidation_invalidMethod() {
        PaymentValidationHandler handler = new PaymentValidationHandler();
        
        ReservationRequest request = new ReservationRequest();
        request.setCheckIn(LocalDate.of(2026, 12, 1));
        request.setCheckOut(LocalDate.of(2026, 12, 5));
        request.setPaymentMethod("BITCOIN");
        
        assertThrows(HotelException.class, () -> handler.validate(request));
    }

    @Test
    void testPaymentValidation_validMethod() {
        PaymentValidationHandler handler = new PaymentValidationHandler();
        
        ReservationRequest request = new ReservationRequest();
        request.setCheckIn(LocalDate.of(2026, 12, 1));
        request.setCheckOut(LocalDate.of(2026, 12, 5));
        request.setPaymentMethod("CREDIT_CARD");
        
        assertDoesNotThrow(() -> handler.validate(request));
    }
}
