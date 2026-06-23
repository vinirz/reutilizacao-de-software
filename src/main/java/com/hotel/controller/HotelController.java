package com.hotel.controller;

import com.hotel.dto.RoomCreationRequest;
import com.hotel.exception.HotelException;
import com.hotel.model.Hotel;
import com.hotel.model.Room;
import com.hotel.patterns.factory.RoomFactory;
import com.hotel.patterns.factory.RoomFactoryProvider;
import com.hotel.repository.HotelRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/hotels")
@Tag(name = "Hotéis", description = "Operações de consulta de hotéis e quartos")
public class HotelController {

    private static final Logger logger = Logger.getLogger(HotelController.class.getName());

    
    private final HotelRepository hotelRepository;
    private final RoomFactoryProvider roomFactoryProvider;

    public HotelController(HotelRepository hotelRepository, RoomFactoryProvider roomFactoryProvider) {
        this.hotelRepository = hotelRepository;
        this.roomFactoryProvider = roomFactoryProvider;
    }

    
    @GetMapping
    @Operation(summary = "Listar todos os hotéis", description = "Retorna a lista completa de hotéis cadastrados")
    public ResponseEntity<List<Hotel>> getAllHotels() {
        logger.info("Consultando todos os hotéis");
        List<Hotel> hotels = hotelRepository.findAll();
        return ResponseEntity.ok(hotels);
    }

    
    @GetMapping("/{id}/rooms")
    @Operation(summary = "Listar quartos de um hotel", description = "Retorna todos os quartos de um hotel específico")
    public ResponseEntity<List<Room>> getRooms(@PathVariable Long id) {
        logger.info("Consultando quartos do hotel com ID: " + id);

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelException("Hotel não encontrado com ID: " + id));

        return ResponseEntity.ok(hotel.getRooms());
    }

    
    @GetMapping("/{id}/rooms/available")
    @Operation(summary = "Listar quartos disponíveis",
               description = "Retorna os quartos disponíveis de um hotel para o período informado")
    public ResponseEntity<List<Room>> getAvailableRooms(
            @PathVariable Long id,
            @RequestParam LocalDate checkIn,
            @RequestParam LocalDate checkOut) {

        logger.info("Consultando quartos disponíveis do hotel " + id
                + " para o período de " + checkIn + " a " + checkOut);

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelException("Hotel não encontrado com ID: " + id));

        
        List<Room> availableRooms = hotel.getRooms().stream()
                .filter(Room::isAvailable)
                .collect(Collectors.toList());

        return ResponseEntity.ok(availableRooms);
    }

    @PostMapping("/{id}/rooms")
    @Operation(summary = "Adicionar um quarto ao hotel",
               description = "Cria um novo quarto usando o Factory Pattern e adiciona ao hotel")
    public ResponseEntity<Room> addRoom(
            @PathVariable Long id,
            @Valid @RequestBody RoomCreationRequest request) {

        logger.info("Adicionando quarto " + request.getNumber() + " do tipo " + request.getType() + " ao hotel " + id);

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelException("Hotel não encontrado com ID: " + id));

        RoomFactory factory = roomFactoryProvider.getFactory(request.getType());
        Room room = factory.createRoom(request.getNumber());
        room.setHotel(hotel);

        hotel.getRooms().add(room);
        hotelRepository.save(hotel);

        return ResponseEntity.ok(room);
    }
}
