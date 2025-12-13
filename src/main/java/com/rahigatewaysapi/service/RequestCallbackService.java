package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.entity.RequestCallback;
import com.rahigatewaysapi.repository.PackageRepository;
import com.rahigatewaysapi.repository.RequestCallbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RequestCallbackService {

    @Autowired
    private RequestCallbackRepository requestCallbackRepo;

    @Autowired
    private PackageRepository packageRepo;

    public RequestCallback submitCallback(
            String fullName,
            String email,
            String phone,
            String message,
            String packageId
    ) {
        PackageEntity pkg = packageRepo.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        RequestCallback rc = new RequestCallback();
        rc.setFullName(fullName);
        rc.setEmail(email);
        rc.setPhone(phone);
        rc.setMessage(message);
        rc.setPkg(pkg);

        requestCallbackRepo.save(rc);

        // Email functionality removed

        return rc;
    }
}
