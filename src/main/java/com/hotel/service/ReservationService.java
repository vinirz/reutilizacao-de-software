package com.hotel.service;

import com.hotel.dto.ReservationRequest;
import com.hotel.dto.ReservationResponse;
import com.hotel.model.Reservation;
import com.hotel.patterns.facade.ReservationFacade;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;


@Service
public class ReservationService {

    private static final Logger logger = Logger.getLogger(ReservationService.class.getName());

    
    private final ReservationFacade reservationFacade;

    
    public ReservationService(ReservationFacade reservationFacade) {
        this.reservationFacade = reservationFacade;
    }

    
    public ReservationResponse createReservation(ReservationRequest request) {
        logger.info("Serviço: Iniciando criação de reserva para " + request.getGuestName());
        ReservationResponse response = reservationFacade.createReservation(request);
        logger.info("Serviço: Reserva criada com sucesso - " + response.getReservationId());
        return response;
    }

    
    public Reservation findReservation(Long id) {
        logger.info("Serviço: Buscando reserva com ID " + id);
        Reservation reservation = reservationFacade.findReservation(id);
        logger.info("Serviço: Reserva encontrada - " + reservation.getReservationId());
        return reservation;
    }

    
    public Reservation cancelReservation(Long id) {
        logger.info("Serviço: Iniciando cancelamento da reserva com ID " + id);
        Reservation reservation = reservationFacade.cancelReservation(id);
        logger.info("Serviço: Reserva cancelada com sucesso - " + reservation.getReservationId());
        return reservation;
    }
}
