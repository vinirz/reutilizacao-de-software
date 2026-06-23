package com.hotel.patterns.factory;

import com.hotel.exception.HotelException;
import com.hotel.model.RoomType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


@Component
public class RoomFactoryProvider {

    
    private final Map<RoomType, RoomFactory> factories = new HashMap<>();

    
    public RoomFactoryProvider() {
        factories.put(RoomType.STANDARD, new StandardRoomFactory());
        factories.put(RoomType.DELUXE, new DeluxeRoomFactory());
        factories.put(RoomType.SUITE, new SuiteRoomFactory());
    }

    
    public RoomFactory getFactory(RoomType type) {
        return Optional.ofNullable(factories.get(type))
                .orElseThrow(() -> new HotelException("Tipo de quarto não encontrado: " + type));
    }
}
