package com.hotel.patterns.strategy;

import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.logging.Logger;


@Component
public class PricingStrategyFactory {

    private static final Logger logger = Logger.getLogger(PricingStrategyFactory.class.getName());

    
    public PricingStrategy getStrategy(LocalDate checkIn) {
        DayOfWeek dayOfWeek = checkIn.getDayOfWeek();

        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            logger.info("Estratégia selecionada: Fim de Semana (check-in em " + dayOfWeek + ")");
            return new WeekendPricingStrategy();
        }

        logger.info("Estratégia selecionada: Regular (check-in em " + dayOfWeek + ")");
        return new RegularPricingStrategy();
    }
}
