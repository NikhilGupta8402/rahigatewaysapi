package com.rahigatewaysapi.service;

import java.util.List;
import java.util.Optional;

import com.rahigatewaysapi.entity.Payment;

public interface PaymentService {
    Payment create(Payment p);
    Optional<Payment> get(Integer id);
    List<Payment> getByBooking(Integer bookingID);
    void delete(Integer id);
}
