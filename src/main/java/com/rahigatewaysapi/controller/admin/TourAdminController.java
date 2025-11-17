package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.entity.Tour;
import com.rahigatewaysapi.service.FileStorageService;
import com.rahigatewaysapi.service.TourService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tours")
@PreAuthorize("hasRole('ADMIN')")
public class TourAdminController {

    private final TourService service;
    private final FileStorageService fileStorageService;
    
    @Autowired
    public TourAdminController(TourService service, FileStorageService fileStorageService) {
		this.service = service;
		this.fileStorageService = fileStorageService;
	}

    @GetMapping("/all")
    public List<Tour> all() { return service.getAll(); }

    @PostMapping("/create")
    public Tour create(@RequestBody Tour t) { return service.create(t); }

    @PutMapping("/update/{id}")
    public Tour update(@PathVariable Integer id, @RequestBody Tour t) {
        return service.update(id, t);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }

    @PostMapping("/{id}/upload-image")
    public Tour uploadImage(
            @PathVariable Integer id,
            @RequestParam("file") MultipartFile file
    ) {
        String imageUrl = fileStorageService.saveFile(file);
        return service.uploadImage(id, imageUrl);
    }
}
