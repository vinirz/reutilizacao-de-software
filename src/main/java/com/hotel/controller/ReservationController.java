package com.hotel.controller;

import com.hotel.dto.ReservationRequest;
import com.hotel.dto.ReservationResponse;
import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.logging.Logger;


@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservas", description = "Operações de criação, consulta e cancelamento de reservas")
public class ReservationController {

    private static final Logger logger = Logger.getLogger(ReservationController.class.getName());

    
    private final ReservationService reservationService;

    
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    
    @PostMapping
    @Operation(summary = "Criar uma nova reserva",
               description = "Cria uma reserva com validação, cálculo de preço e processamento de pagamento")
    public ResponseEntity<ReservationResponse> createReservation(
            @Valid @RequestBody ReservationRequest request) {

        logger.info("Recebida requisição para criar reserva");
        ReservationResponse response = reservationService.createReservation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar reserva por ID", description = "Retorna os detalhes de uma reserva específica")
    public ResponseEntity<Reservation> getReservation(@PathVariable Long id) {
        logger.info("Recebida requisição para buscar reserva com ID: " + id);
        Reservation reservation = reservationService.findReservation(id);
        return ResponseEntity.ok(reservation);
    }

    
    @DeleteMapping("/{id}")
    @Operation(summary = "Cancelar uma reserva", description = "Cancela a reserva e libera o quarto para novas reservas")
    public ResponseEntity<Map<String, String>> cancelReservation(@PathVariable Long id) {
        logger.info("Recebida requisição para cancelar reserva com ID: " + id);
        Reservation cancelled = reservationService.cancelReservation(id);
        return ResponseEntity.ok(Map.of(
                "message", "Reserva cancelada com sucesso",
                "reservationId", cancelled.getReservationId(),
                "status", cancelled.getStatus()
        ));
    }
}
