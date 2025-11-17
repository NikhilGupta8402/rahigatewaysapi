package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.entity.Booking;
import com.rahigatewaysapi.entity.Customer;
import com.rahigatewaysapi.service.AdminService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminManagementController {

    private final AdminService adminService;

    @Autowired
    public AdminManagementController(AdminService adminService) {
		this.adminService = adminService;
	}
    @GetMapping("/bookings")
    public List<Booking> bookings() {
        return adminService.getAllBookings();
    }

    @GetMapping("/customers")
    public List<Customer> customers() {
        return adminService.getAllCustomers();
    }
}
