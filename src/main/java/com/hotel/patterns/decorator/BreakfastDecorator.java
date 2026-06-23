package com.hotel.patterns.decorator;

import java.util.logging.Logger;

public class BreakfastDecorator implements IReservationDecorator {

    private static final Logger logger = Logger.getLogger(BreakfastDecorator.class.getName());

    private final IReservationDecorator wrapped;

    public BreakfastDecorator(IReservationDecorator wrapped) {
        this.wrapped = wrapped;
        logger.info("Adicionando serviço de café da manhã");
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + 50.00;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " - Café da manhã incluído";
    }
}
