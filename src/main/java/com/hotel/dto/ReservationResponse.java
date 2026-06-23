package com.hotel.dto;

import java.time.LocalDate;


public class ReservationResponse {

    
    private String reservationId;

    
    private String guestName;

    
    private String roomDescription;

    
    private double totalPrice;

    
    private LocalDate checkIn;

    
    private LocalDate checkOut;

    
    private String status;

    
    public ReservationResponse() {
    }

    
    public ReservationResponse(String reservationId, String guestName, String roomDescription,
                               double totalPrice, LocalDate checkIn, LocalDate checkOut,
                               String status) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomDescription = roomDescription;
        this.totalPrice = totalPrice;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = status;
    }

    
    
    

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public void setRoomDescription(String roomDescription) {
        this.roomDescription = roomDescription;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
