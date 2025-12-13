package com.rahigatewaysapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.rahigatewaysapi.dto.CallbackRequestDto;
import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.repository.PackageRepository;

@Service
public class EmailService {

	@Autowired
    private PackageRepository packageRepo;
    @Autowired
    private JavaMailSender mailSender;

    @Value("${admin.email}")
    private String adminEmail;

    public void sendCallbackEmail(CallbackRequestDto request) {

    	PackageEntity pkg = packageRepo.findById(request.getPackageId())
                .orElseThrow(() -> new RuntimeException("Package not found"));
    	
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(adminEmail);
        message.setSubject("New Callback Request");
        message.setText(
            "New callback request received:\n\n" +
        "PackageID: "+pkg.getPackageID()+"\n"+
      	"Package Name: "+pkg.getPackageName()+"\n"+	
            "Name: " + request.getFullName() + "\n" +
            "Email: " + request.getEmail() + "\n" +
            "Phone: " + request.getPhone() + "\n" +
            "Message: " + request.getMessage()
        );

        mailSender.send(message);
    }
}
