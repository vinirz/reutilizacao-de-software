package com.hotel.patterns.observer;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class ReservationEventPublisher {

    private static final Logger logger = Logger.getLogger(ReservationEventPublisher.class.getName());

    
    private final ApplicationEventPublisher eventPublisher;

    
    public ReservationEventPublisher(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    
    public void publishReservationEvent(String reservationId, String guestName,
                                        String guestEmail, String eventType) {
        logger.info("Publicando evento de reserva: " + eventType + " para " + reservationId);

        ReservationEvent event = new ReservationEvent(this, reservationId, guestName,
                guestEmail, eventType);
        eventPublisher.publishEvent(event);
    }
}
