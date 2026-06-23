package com.hotel.patterns.observer;

import org.springframework.context.ApplicationEvent;


public class ReservationEvent extends ApplicationEvent {

    
    private final String reservationId;

    
    private final String guestName;

    
    private final String guestEmail;

    
    private final String eventType;

    
    public ReservationEvent(Object source, String reservationId, String guestName,
                            String guestEmail, String eventType) {
        super(source);
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
        this.eventType = eventType;
    }

    
    public String getReservationId() {
        return reservationId;
    }

    
    public String getGuestName() {
        return guestName;
    }

    
    public String getGuestEmail() {
        return guestEmail;
    }

    
    public String getEventType() {
        return eventType;
    }
}
