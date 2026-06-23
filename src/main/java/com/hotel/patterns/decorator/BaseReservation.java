package com.hotel.patterns.decorator;


public class BaseReservation implements ReservationDecorator {

    
    private final double basePrice;

    
    private final String baseDescription;

    
    public BaseReservation(double basePrice, String baseDescription) {
        this.basePrice = basePrice;
        this.baseDescription = baseDescription;
    }

    
    @Override
    public double getPrice() {
        return basePrice;
    }

    
    @Override
    public String getDescription() {
        return baseDescription;
    }
}
