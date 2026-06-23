package com.hotel.factory;

import com.hotel.exception.HotelException;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.patterns.factory.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class RoomFactoryTest {

    @Test
    void testStandardRoomFactory() {
        RoomFactory factory = new StandardRoomFactory();
        Room room = factory.createRoom("101");
        
        assertEquals(RoomType.STANDARD, room.getType());
        assertEquals(150.00, room.getPricePerNight());
        assertTrue(room.isAvailable());
        assertEquals("101", room.getNumber());
    }

    @Test
    void testDeluxeRoomFactory() {
        RoomFactory factory = new DeluxeRoomFactory();
        Room room = factory.createRoom("201");
        
        assertEquals(RoomType.DELUXE, room.getType());
        assertEquals(250.00, room.getPricePerNight());
        assertTrue(room.isAvailable());
    }

    @Test
    void testSuiteRoomFactory() {
        RoomFactory factory = new SuiteRoomFactory();
        Room room = factory.createRoom("301");
        
        assertEquals(RoomType.SUITE, room.getType());
        assertEquals(500.00, room.getPricePerNight());
        assertTrue(room.isAvailable());
    }

    @Test
    void testRoomFactoryProvider() {
        RoomFactoryProvider provider = new RoomFactoryProvider();
        
        assertNotNull(provider.getFactory(RoomType.STANDARD));
        assertNotNull(provider.getFactory(RoomType.DELUXE));
        assertNotNull(provider.getFactory(RoomType.SUITE));
    }

    @Test
    void testRoomFactoryProviderInvalidType() {
        RoomFactoryProvider provider = new RoomFactoryProvider();
        
        assertThrows(HotelException.class, () -> {
            provider.getFactory(null);
        });
    }
}
