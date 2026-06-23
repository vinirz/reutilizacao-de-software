package com.hotel.patterns.adapter;

import java.util.logging.Logger;


public class ExternalPaymentGateway {

    private static final Logger logger = Logger.getLogger(ExternalPaymentGateway.class.getName());

    
    public boolean processTransaction(String transactionId, double amount) {
        
        logger.info("[GATEWAY EXTERNO] Processando transação " + transactionId + " no valor de R$" + amount);
        return amount <= 10000.00;
    }
}
