package com.hotel.patterns.strategy;

import java.time.LocalDate;

public interface IPricingStrategy {

    double calculatePrice(double basePrice, long numberOfNights, LocalDate checkIn);

    String getStrategyName();
}
