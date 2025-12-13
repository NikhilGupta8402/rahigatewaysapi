package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/packages")
@CrossOrigin
public class PackageController {

    @Autowired
    private PackageRepository packageRepo;

    @GetMapping
    public List<PackageEntity> getAllPackages() {
        return packageRepo.findAll();
    }

    @GetMapping("/{id}")
    public PackageEntity getPackageById(@PathVariable String id) {
        return packageRepo.findById(id)
                .orElse(null);
    }
}
