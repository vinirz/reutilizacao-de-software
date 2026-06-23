package com.hotel.patterns.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class EmailNotificationListener {

    private static final Logger logger = Logger.getLogger(EmailNotificationListener.class.getName());

    
    @EventListener
    public void handleReservationEvent(ReservationEvent event) {
        
        logger.info("[EMAIL] Enviando notificação por email para " + event.getGuestEmail());
        logger.info("[EMAIL] Reserva " + event.getReservationId() + " - Status: " + event.getEventType());
    }
}
