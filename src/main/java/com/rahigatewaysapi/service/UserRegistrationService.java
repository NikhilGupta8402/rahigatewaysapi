package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.UserRegistration;
import java.util.Optional;

public interface UserRegistrationService {
    UserRegistration register(UserRegistration u);
    Optional<UserRegistration> findByEmail(String email);
}
