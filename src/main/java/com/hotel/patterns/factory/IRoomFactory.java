package com.hotel.patterns.factory;

import com.hotel.model.Room;

public interface IRoomFactory {
    Room createRoom(String number);
}
