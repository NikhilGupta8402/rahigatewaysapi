package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.dto.CallbackRequestDto;
import com.rahigatewaysapi.entity.RequestCallback;
import com.rahigatewaysapi.service.EmailService;
import com.rahigatewaysapi.service.RequestCallbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/callback")
@CrossOrigin
public class RequestCallbackController {

    @Autowired
    private RequestCallbackService callbackService;

    @Autowired
    private EmailService emailService;
    
    @PostMapping("/submit")
    public String submitCallback(@RequestBody CallbackRequestDto dto) {

        callbackService.submitCallback(
                dto.getFullName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getMessage(),
                dto.getPackageId()
        );
        
        emailService.sendCallbackEmail(dto);
        
        return "Callback request submitted successfully!";
    }
}
