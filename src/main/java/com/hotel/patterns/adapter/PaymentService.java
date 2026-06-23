package com.hotel.patterns.adapter;


public interface PaymentService {

    
    boolean processPayment(String reservationId, double amount, String paymentMethod);
}
