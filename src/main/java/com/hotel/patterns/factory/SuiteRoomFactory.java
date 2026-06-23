package com.hotel.patterns.factory;

import com.hotel.model.Room;
import com.hotel.model.RoomType;

import java.util.logging.Logger;


public class SuiteRoomFactory implements RoomFactory {

    private static final Logger logger = Logger.getLogger(SuiteRoomFactory.class.getName());

    
    @Override
    public Room createRoom(String number) {
        logger.info("Criando quarto Suite: " + number);

        Room room = new Room();
        room.setNumber(number);
        room.setType(RoomType.SUITE);
        room.setPricePerNight(500.00);
        room.setDescription("Suíte Presidencial Premium");
        room.setAvailable(true);

        return room;
    }
}
