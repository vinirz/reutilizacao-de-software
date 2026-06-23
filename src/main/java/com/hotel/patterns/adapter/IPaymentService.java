package com.hotel.patterns.adapter;

public interface IPaymentService {

    boolean processPayment(String reservationId, double amount, String paymentMethod);
}
