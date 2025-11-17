package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.Customer;
import com.rahigatewaysapi.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

	@Autowired
    CustomerRepository repo;

    public Customer getByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer updateProfile(String email, Customer updated) {
        Customer c = getByEmail(email);

        c.setFirstName(updated.getFirstName());
        c.setLastName(updated.getLastName());
        c.setPhone(updated.getPhone());

        return repo.save(c);
    }
}
