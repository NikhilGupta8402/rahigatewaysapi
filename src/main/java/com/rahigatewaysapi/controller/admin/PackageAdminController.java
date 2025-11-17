package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.service.FileStorageService;
import com.rahigatewaysapi.service.PackageService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin/packages")
@PreAuthorize("hasRole('ADMIN')")
public class PackageAdminController {

    private final PackageService service;
    private final FileStorageService fileStorageService;

    @Autowired
    public PackageAdminController(PackageService service, FileStorageService fileStorageService) {
		this.service = service;
		this.fileStorageService = fileStorageService;
	}
    
    @GetMapping("/all")
    public List<PackageEntity> all() { return service.getAll(); }

    @PostMapping("/create")
    public PackageEntity create(@RequestBody PackageEntity p) { return service.create(p); }

    @PutMapping("/update/{id}")
    public PackageEntity update(@PathVariable String id, @RequestBody PackageEntity p) {
        return service.update(id, p);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) { service.delete(id); }

    @PostMapping("/{id}/upload-image")
    public PackageEntity uploadImage(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file
    ) {
        String imageUrl = fileStorageService.saveFile(file);
        return service.uploadImage(id, imageUrl);
    }
}
