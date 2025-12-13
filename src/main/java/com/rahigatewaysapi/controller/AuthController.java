package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.dto.LoginRequest;
import com.rahigatewaysapi.entity.UserRegistration;
import com.rahigatewaysapi.repository.UserRegistrationRepository;
import com.rahigatewaysapi.security.JwtUtil;

import java.util.Map;

import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRegistrationRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager am, UserRegistrationRepository ur, PasswordEncoder e, JwtUtil ju) {
        this.authManager = am;
        this.userRepo = ur;
        this.encoder = e;
        this.jwtUtil = ju;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest req) {

        authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
        );

        UserRegistration user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        return Map.of(
            "token", token,
            "role", user.getRole(),
            "userId", user.getUserID(),
            "firstName", user.getFirstName(),
            "lastName", user.getLastName()
        );
    }

}
