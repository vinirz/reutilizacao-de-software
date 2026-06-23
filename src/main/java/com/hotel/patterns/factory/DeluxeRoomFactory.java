package com.hotel.patterns.factory;

import com.hotel.model.Room;
import com.hotel.model.RoomType;

import java.util.logging.Logger;


public class DeluxeRoomFactory implements RoomFactory {

    private static final Logger logger = Logger.getLogger(DeluxeRoomFactory.class.getName());

    
    @Override
    public Room createRoom(String number) {
        logger.info("Criando quarto Deluxe: " + number);

        Room room = new Room();
        room.setNumber(number);
        room.setType(RoomType.DELUXE);
        room.setPricePerNight(250.00);
        room.setDescription("Quarto Deluxe com Vista");
        room.setAvailable(true);

        return room;
    }
}
