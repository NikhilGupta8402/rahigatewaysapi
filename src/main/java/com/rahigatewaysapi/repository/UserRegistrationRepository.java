package com.rahigatewaysapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahigatewaysapi.entity.UserRegistration;

import java.util.Optional;

@Repository
public interface UserRegistrationRepository extends JpaRepository<UserRegistration, Integer> {
    Optional<UserRegistration> findByEmail(String email);
}
