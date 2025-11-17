package com.rahigatewaysapi.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rahigatewaysapi.entity.Payment;
import com.rahigatewaysapi.repository.PaymentRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
	@Autowired
    PaymentRepository repo;
    @Override public Payment create(Payment p){ return repo.save(p); }
    @Override public Optional<Payment> get(Integer id){ return repo.findById(id); }
    @Override public List<Payment> getByBooking(Integer bookingID){ return repo.findByBookingBookingID(bookingID); }
    @Override public void delete(Integer id){ repo.deleteById(id); }
}
