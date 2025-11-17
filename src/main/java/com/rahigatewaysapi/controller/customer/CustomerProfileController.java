package com.rahigatewaysapi.controller.customer;

import com.rahigatewaysapi.entity.Customer;
import com.rahigatewaysapi.service.CustomerService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer/profile")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CUSTOMER')")
public class CustomerProfileController {

    private final CustomerService service;
    
    @Autowired
    public CustomerProfileController(CustomerService service) {
    	super();
    	this.service = service;
    }
    

    @GetMapping("/me")
    public Customer me(Authentication auth) {
        return service.getByEmail(auth.getName());
    }


	@PutMapping("/update")
    public Customer update(
            Authentication auth,
            @RequestBody Customer updated
    ) {
        return service.updateProfile(auth.getName(), updated);
    }
}
