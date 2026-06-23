package com.hotel.patterns.chain;

import com.hotel.dto.ReservationRequest;
import com.hotel.exception.HotelException;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.logging.Logger;


@Component
public class PaymentValidationHandler extends AbstractValidationHandler {

    private static final Logger logger = Logger.getLogger(PaymentValidationHandler.class.getName());

    
    private static final Set<String> ACCEPTED_PAYMENT_METHODS = Set.of(
            "CREDIT_CARD",
            "DEBIT_CARD",
            "PIX"
    );

    
    @Override
    public void validate(ReservationRequest request) {
        String method = request.getPaymentMethod();

        if (method == null || method.isBlank()) {
            throw new HotelException("O método de pagamento é obrigatório");
        }

        if (!ACCEPTED_PAYMENT_METHODS.contains(method)) {
            throw new HotelException("Método de pagamento inválido: " + method);
        }

        logger.info("Validação de pagamento: OK");

        
        validateNext(request);
    }
}
