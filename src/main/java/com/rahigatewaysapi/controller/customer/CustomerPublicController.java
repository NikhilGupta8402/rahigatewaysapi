package com.rahigatewaysapi.controller.customer;

import com.rahigatewaysapi.entity.*;
import com.rahigatewaysapi.repository.*;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/public")
public class CustomerPublicController {

    private final TourRepository tourRepo;
    private final PackageRepository packageRepo;
    private final PromotionRepository promoRepo;
    private final DestinationRepository destRepo;
    
    @Autowired
    public CustomerPublicController(TourRepository tourRepo, PackageRepository packageRepo,
									PromotionRepository promoRepo, DestinationRepository destRepo) {
		this.tourRepo = tourRepo;
		this.packageRepo = packageRepo;
		this.promoRepo = promoRepo;
		this.destRepo = destRepo;
	}

    @GetMapping("/tours")
    public List<Tour> allTours() {
        return tourRepo.findAll();
    }

    @GetMapping("/tours/{id}")
    public Tour tourById(@PathVariable Integer id) {
        return tourRepo.findById(id).orElseThrow();
    }

    @GetMapping("/packages")
    public List<PackageEntity> allPackages() {
        return packageRepo.findAll();
    }

    @GetMapping("/promotions")
    public List<Promotion> allPromotions() {
        return promoRepo.findAll();
    }

    @GetMapping("/destinations")
    public List<Destination> allDestinations() {
        return destRepo.findAll();
    }
}
