package com.rahigatewaysapi.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rahigatewaysapi.repository.UserRegistrationRepository;
import com.rahigatewaysapi.entity.UserRegistration;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserRegistrationServiceImpl implements UserRegistrationService {
	
	@Autowired
    UserRegistrationRepository repo;
    
    @Override public UserRegistration register(UserRegistration u){ return repo.save(u); }
    @Override public Optional<UserRegistration> findByEmail(String email){ return repo.findByEmail(email); }
}
