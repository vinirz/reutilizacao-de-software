package com.hotel.patterns.strategy;

import java.time.LocalDate;
import java.util.logging.Logger;


public class RegularPricingStrategy implements PricingStrategy {

    private static final Logger logger = Logger.getLogger(RegularPricingStrategy.class.getName());

    
    @Override
    public double calculatePrice(double basePrice, long numberOfNights, LocalDate checkIn) {
        double result = basePrice * numberOfNights;
        logger.info("Aplicando precificação regular: R$" + result);
        return result;
    }

    
    @Override
    public String getStrategyName() {
        return "Regular";
    }
}
