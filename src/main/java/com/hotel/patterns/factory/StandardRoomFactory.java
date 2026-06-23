package com.hotel.patterns.factory;

import com.hotel.model.Room;
import com.hotel.model.RoomType;

import java.util.logging.Logger;


public class StandardRoomFactory implements RoomFactory {

    private static final Logger logger = Logger.getLogger(StandardRoomFactory.class.getName());

    
    @Override
    public Room createRoom(String number) {
        logger.info("Criando quarto Standard: " + number);

        Room room = new Room();
        room.setNumber(number);
        room.setType(RoomType.STANDARD);
        room.setPricePerNight(150.00);
        room.setDescription("Quarto Standard Confortável");
        room.setAvailable(true);

        return room;
    }
}
