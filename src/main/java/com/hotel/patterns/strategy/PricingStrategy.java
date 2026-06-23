package com.hotel.patterns.strategy;

import java.time.LocalDate;


public interface PricingStrategy {

    
    double calculatePrice(double basePrice, long numberOfNights, LocalDate checkIn);

    
    String getStrategyName();
}
