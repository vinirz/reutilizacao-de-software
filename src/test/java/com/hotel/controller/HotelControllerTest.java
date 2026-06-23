package com.hotel.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hotel.dto.RoomCreationRequest;
import com.hotel.model.Hotel;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.patterns.factory.IRoomFactory;
import com.hotel.patterns.factory.RoomFactoryProvider;
import com.hotel.repository.IHotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.ArrayList;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class HotelControllerTest {

    private MockMvc mockMvc;

    @Mock
    private IHotelRepository hotelRepository;

    @Mock
    private RoomFactoryProvider roomFactoryProvider;

    @InjectMocks
    private HotelController hotelController;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(hotelController).build();
    }

    @Test
    void testAddRoomSuccess() throws Exception {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Hotel Sunrise");
        hotel.setRooms(new ArrayList<>());

        Room room = new Room();
        room.setNumber("104");
        room.setType(RoomType.STANDARD);
        room.setPricePerNight(150.00);
        room.setAvailable(true);
        room.setDescription("Quarto Standard Confortável");

        IRoomFactory roomFactory = mock(IRoomFactory.class);

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(roomFactoryProvider.getFactory(RoomType.STANDARD)).thenReturn(roomFactory);
        when(roomFactory.createRoom("104")).thenReturn(room);
        when(hotelRepository.save(any(Hotel.class))).thenReturn(hotel);

        RoomCreationRequest request = new RoomCreationRequest("104", RoomType.STANDARD);

        mockMvc.perform(post("/api/hotels/1/rooms")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.number").value("104"))
                .andExpect(jsonPath("$.type").value("STANDARD"))
                .andExpect(jsonPath("$.pricePerNight").value(150.00));

        verify(hotelRepository).save(any(Hotel.class));
    }
}
