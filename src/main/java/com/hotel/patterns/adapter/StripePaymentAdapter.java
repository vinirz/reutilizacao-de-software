package com.hotel.patterns.adapter;

import com.hotel.exception.HotelException;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class StripePaymentAdapter implements PaymentService {

    private static final Logger logger = Logger.getLogger(StripePaymentAdapter.class.getName());

    
    private final ExternalPaymentGateway externalGateway;

    
    public StripePaymentAdapter() {
        this.externalGateway = new ExternalPaymentGateway();
    }

    
    @Override
    public boolean processPayment(String reservationId, double amount, String paymentMethod) {
        logger.info("Adaptando pagamento para gateway externo - Reserva: " + reservationId);

        
        
        String transactionId = "TXN-" + reservationId + "-" + paymentMethod;
        boolean result = externalGateway.processTransaction(transactionId, amount);

        if (!result) {
            throw new HotelException("Pagamento recusado pelo gateway externo");
        }

        logger.info("Pagamento processado com sucesso - Reserva: " + reservationId);
        return true;
    }
}
