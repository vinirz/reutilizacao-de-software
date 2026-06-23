package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;

public interface IValidationHandler {
    void setNext(IValidationHandler next);
    void validate(ReservationRequest request);
}
