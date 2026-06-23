package com.hotel.dto;

import com.hotel.model.RoomType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoomCreationRequest {

    @NotBlank
    private String number;

    @NotNull
    private RoomType type;

    public RoomCreationRequest() {
    }

    public RoomCreationRequest(String number, RoomType type) {
        this.number = number;
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public RoomType getType() {
        return type;
    }

    public void setType(RoomType type) {
        this.type = type;
    }
}
