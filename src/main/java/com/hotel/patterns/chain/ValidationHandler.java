package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;


public interface ValidationHandler {
    void setNext(ValidationHandler next);
    void validate(ReservationRequest request);
}
