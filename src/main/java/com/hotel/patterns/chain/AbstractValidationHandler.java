package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;


public abstract class AbstractValidationHandler implements ValidationHandler {

    
    protected ValidationHandler next;

    
    @Override
    public void setNext(ValidationHandler next) {
        this.next = next;
    }

    
    protected void validateNext(ReservationRequest request) {
        if (next != null) {
            next.validate(request);
        }
    }
}
