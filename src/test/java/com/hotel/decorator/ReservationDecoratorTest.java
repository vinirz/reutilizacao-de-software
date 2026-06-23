package com.hotel.decorator;

import com.hotel.patterns.decorator.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ReservationDecoratorTest {

    @Test
    void testBaseReservation() {
        ReservationDecorator base = new BaseReservation(1000.00, "Quarto Deluxe");
        
        assertEquals(1000.00, base.getPrice());
        assertEquals("Quarto Deluxe", base.getDescription());
    }

    @Test
    void testBreakfastDecorator() {
        ReservationDecorator base = new BaseReservation(1000.00, "Quarto Deluxe");
        ReservationDecorator withBreakfast = new BreakfastDecorator(base);
        
        assertEquals(1050.00, withBreakfast.getPrice());
        assertTrue(withBreakfast.getDescription().contains("Café da manhã incluído"));
    }

    @Test
    void testParkingDecorator() {
        ReservationDecorator base = new BaseReservation(1000.00, "Quarto Deluxe");
        ReservationDecorator withParking = new ParkingDecorator(base);
        
        assertEquals(1030.00, withParking.getPrice());
        assertTrue(withParking.getDescription().contains("Estacionamento incluído"));
    }

    @Test
    void testSpaDecorator() {
        ReservationDecorator base = new BaseReservation(1000.00, "Quarto Deluxe");
        ReservationDecorator withSpa = new SpaDecorator(base);
        
        assertEquals(1080.00, withSpa.getPrice());
        assertTrue(withSpa.getDescription().contains("Pacote Spa incluído"));
    }

    @Test
    void testMultipleDecorators() {
        ReservationDecorator base = new BaseReservation(1000.00, "Quarto Deluxe");
        ReservationDecorator decorated = new BreakfastDecorator(base);    
        decorated = new ParkingDecorator(decorated);                       
        decorated = new SpaDecorator(decorated);                           
        
        assertEquals(1160.00, decorated.getPrice());
        assertTrue(decorated.getDescription().contains("Café da manhã incluído"));
        assertTrue(decorated.getDescription().contains("Estacionamento incluído"));
        assertTrue(decorated.getDescription().contains("Pacote Spa incluído"));
    }
}
