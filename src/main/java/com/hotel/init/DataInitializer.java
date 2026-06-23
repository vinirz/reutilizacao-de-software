package com.hotel.init;

import com.hotel.model.Hotel;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.repository.HotelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = Logger.getLogger(DataInitializer.class.getName());

    
    private final HotelRepository hotelRepository;

    
    public DataInitializer(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    
    @Override
    public void run(String... args) {
        
        
        
        Hotel hotel1 = new Hotel();
        hotel1.setName("Hotel Sunrise");
        hotel1.setCity("São Paulo");

        List<Room> rooms1 = new ArrayList<>();

        Room room101 = new Room();
        room101.setNumber("101");
        room101.setType(RoomType.STANDARD);
        room101.setPricePerNight(150.00);
        room101.setDescription("Quarto Standard Confortável");
        room101.setAvailable(true);
        room101.setHotel(hotel1);
        rooms1.add(room101);

        Room room102 = new Room();
        room102.setNumber("102");
        room102.setType(RoomType.DELUXE);
        room102.setPricePerNight(250.00);
        room102.setDescription("Quarto Deluxe com Vista");
        room102.setAvailable(true);
        room102.setHotel(hotel1);
        rooms1.add(room102);

        Room room103 = new Room();
        room103.setNumber("103");
        room103.setType(RoomType.SUITE);
        room103.setPricePerNight(500.00);
        room103.setDescription("Suíte Presidencial Premium");
        room103.setAvailable(true);
        room103.setHotel(hotel1);
        rooms1.add(room103);

        hotel1.setRooms(rooms1);

        
        
        
        Hotel hotel2 = new Hotel();
        hotel2.setName("Hotel Moonlight");
        hotel2.setCity("Rio de Janeiro");

        List<Room> rooms2 = new ArrayList<>();

        Room room201 = new Room();
        room201.setNumber("201");
        room201.setType(RoomType.STANDARD);
        room201.setPricePerNight(150.00);
        room201.setDescription("Quarto Standard Confortável");
        room201.setAvailable(true);
        room201.setHotel(hotel2);
        rooms2.add(room201);

        Room room202 = new Room();
        room202.setNumber("202");
        room202.setType(RoomType.DELUXE);
        room202.setPricePerNight(250.00);
        room202.setDescription("Quarto Deluxe com Vista");
        room202.setAvailable(true);
        room202.setHotel(hotel2);
        rooms2.add(room202);

        Room room203 = new Room();
        room203.setNumber("203");
        room203.setType(RoomType.SUITE);
        room203.setPricePerNight(500.00);
        room203.setDescription("Suíte Presidencial Premium");
        room203.setAvailable(true);
        room203.setHotel(hotel2);
        rooms2.add(room203);

        hotel2.setRooms(rooms2);

        
        hotelRepository.save(hotel1);
        hotelRepository.save(hotel2);

        logger.info("Dados iniciais carregados com sucesso!");
    }
}
