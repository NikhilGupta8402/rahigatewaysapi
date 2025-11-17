package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.Booking;
import com.rahigatewaysapi.entity.Customer;
import com.rahigatewaysapi.repository.BookingRepository;
import com.rahigatewaysapi.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

	@Autowired
    BookingRepository bookingRepo;
	@Autowired
    CustomerRepository customerRepo;

    public List<Booking> getAllBookings() { return bookingRepo.findAll(); }

    public List<Customer> getAllCustomers() { return customerRepo.findAll(); }
}
