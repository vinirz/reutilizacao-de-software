package com.hotel.patterns.decorator;

import java.util.logging.Logger;

public class SpaDecorator implements IReservationDecorator {

    private static final Logger logger = Logger.getLogger(SpaDecorator.class.getName());

    private final IReservationDecorator wrapped;

    public SpaDecorator(IReservationDecorator wrapped) {
        this.wrapped = wrapped;
        logger.info("Adicionando serviço de spa");
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + 80.00;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " - Pacote Spa incluído";
    }
}
