package com.hotel.patterns.decorator;

import java.util.logging.Logger;

public class ParkingDecorator implements IReservationDecorator {

    private static final Logger logger = Logger.getLogger(ParkingDecorator.class.getName());

    private final IReservationDecorator wrapped;

    public ParkingDecorator(IReservationDecorator wrapped) {
        this.wrapped = wrapped;
        logger.info("Adicionando serviço de estacionamento");
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + 30.00;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " - Estacionamento incluído";
    }
}
