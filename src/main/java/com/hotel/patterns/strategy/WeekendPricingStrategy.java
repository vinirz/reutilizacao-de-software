package com.hotel.patterns.strategy;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.logging.Logger;


public class WeekendPricingStrategy implements PricingStrategy {

    private static final Logger logger = Logger.getLogger(WeekendPricingStrategy.class.getName());

    
    private static final double WEEKEND_MULTIPLIER = 1.20;

    
    @Override
    public double calculatePrice(double basePrice, long numberOfNights, LocalDate checkIn) {
        DayOfWeek dayOfWeek = checkIn.getDayOfWeek();

        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            double result = basePrice * numberOfNights * WEEKEND_MULTIPLIER;
            logger.info("Aplicando precificação de fim de semana (20% adicional): R$" + result);
            return result;
        }

        
        double result = basePrice * numberOfNights;
        logger.info("Aplicando precificação regular (sem acréscimo de fim de semana): R$" + result);
        return result;
    }

    
    @Override
    public String getStrategyName() {
        return "Fim de Semana (20% adicional)";
    }
}
