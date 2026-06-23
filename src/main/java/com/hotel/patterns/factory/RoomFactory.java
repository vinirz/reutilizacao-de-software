package com.hotel.patterns.factory;

import com.hotel.model.Room;


public interface RoomFactory {
    Room createRoom(String number);
}
