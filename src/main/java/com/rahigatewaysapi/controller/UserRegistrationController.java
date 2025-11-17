package com.rahigatewaysapi.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rahigatewaysapi.dto.UserRegistrationDto;
import com.rahigatewaysapi.entity.UserRegistration;
import com.rahigatewaysapi.repository.UserRegistrationRepository;
import com.rahigatewaysapi.service.UserRegistrationService;

@RestController
@RequestMapping("/api/auth")
public class UserRegistrationController {
    private final UserRegistrationService userService;
    private final UserRegistrationRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserRegistrationController(UserRegistrationService userService, UserRegistrationRepository userRepo, PasswordEncoder passwordEncoder) {
		this.userService = userService;
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
	}
    @PostMapping("/register")
    public UserRegistrationDto register(@RequestBody UserRegistrationDto dto) {
        UserRegistration user = new UserRegistration();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole() == null ? "CUSTOMER" : dto.getRole());
        userService.register(user);
        UserRegistrationDto out = new UserRegistrationDto();
        out.setUserID(user.getUserID());
        out.setFirstName(user.getFirstName());
        out.setLastName(user.getLastName());
        out.setEmail(user.getEmail());
        out.setRole(user.getRole());
        return out;
    }
}
