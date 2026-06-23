package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;

public abstract class AbstractValidationHandler implements IValidationHandler {

    protected IValidationHandler next;

    @Override
    public void setNext(IValidationHandler next) {
        this.next = next;
    }

    protected void validateNext(ReservationRequest request) {
        if (next != null) {
            next.validate(request);
        }
    }
}
