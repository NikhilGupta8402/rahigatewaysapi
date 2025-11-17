package com.rahigatewaysapi.security;

import org.springframework.stereotype.Service;

import com.rahigatewaysapi.entity.UserRegistration;
import com.rahigatewaysapi.repository.UserRegistrationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;

import java.util.List;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final UserRegistrationRepository userRepo;

    @Autowired
    public AppUserDetailsService(UserRegistrationRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UserRegistration user = userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(() -> "ROLE_" + user.getRole())  // <-- ROLE_ADMIN or ROLE_CUSTOMER
        );
    }
}
