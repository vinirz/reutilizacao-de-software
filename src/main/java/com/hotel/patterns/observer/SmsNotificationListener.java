package com.hotel.patterns.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class SmsNotificationListener {

    private static final Logger logger = Logger.getLogger(SmsNotificationListener.class.getName());

    
    @EventListener
    public void handleReservationEvent(ReservationEvent event) {
        
        logger.info("[SMS] Enviando notificação por SMS para " + event.getGuestName());
        logger.info("[SMS] Reserva " + event.getReservationId() + " - Status: " + event.getEventType());
    }
}
