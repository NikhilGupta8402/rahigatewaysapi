package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.dto.BookingRequestGuest;
import com.rahigatewaysapi.dto.BookingRequestUser;
import com.rahigatewaysapi.entity.*;
import com.rahigatewaysapi.repository.*;
import com.rahigatewaysapi.service.BookingService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import java.util.List;
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final CustomerRepository customerRepo;

    @Autowired
    public BookingController(BookingService bookingService, CustomerRepository customerRepo) {
    			this.bookingService = bookingService;
    					this.customerRepo = customerRepo;
    }
    // ⭐ 1. Guest creates a booking
    @PostMapping("/guest/create")
    public Booking createGuestBooking(@RequestBody BookingRequestGuest req) {
        return bookingService.createGuestBooking(req);
    }

    // ⭐ 2. Registered user booking
    @PostMapping("/user/create")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Booking createUserBooking(
            @RequestBody BookingRequestUser req,
            Authentication auth) {

        String email = auth.getName();
        return bookingService.createUserBooking(email, req);
    }

    // ⭐ 3. Guest booking history
    @GetMapping("/guest-history")
    public List<Booking> guestHistory(@RequestParam String email) {
        return bookingService.getGuestHistory(email);
    }

    // ⭐ 4. Registered user booking history
    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<Booking> myBookings(Authentication auth) {

        String email = auth.getName();
        Customer customer = customerRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        return bookingService.getUserHistory(customer.getCustomerID());
    }
}
