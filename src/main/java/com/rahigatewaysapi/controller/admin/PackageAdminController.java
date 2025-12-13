package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.dto.PackageAdminDto;
import com.rahigatewaysapi.service.PackageAdminService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("/api/admin/packages")
@PreAuthorize("hasRole('ADMIN')")
public class PackageAdminController {

    private final PackageAdminService service;

    public PackageAdminController(PackageAdminService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<PackageAdminDto> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PackageAdminDto one(@PathVariable String id) {
        return service.getOne(id);
    }

    @PostMapping(
            value = "/create",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
        )
        public PackageAdminDto create(
                @ModelAttribute PackageAdminDto dto, // fields from form-data
                @RequestPart(value = "imageFile", required = false) MultipartFile imageFile
        ) {
            // If you want to use file bytes instead of Base64 in dto:
            if (imageFile != null && !imageFile.isEmpty()) {
                try {
                    String base64 = Base64.getEncoder()
                                          .encodeToString(imageFile.getBytes());
                    dto.setImageDataBase64(base64);
                } catch (IOException e) {
                    throw new RuntimeException("Failed to read image file", e);
                }
            }

            return service.create(dto);
        }

        @PutMapping(
            value = "/update/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
        )
        public PackageAdminDto update(@PathVariable String id,
                                      @ModelAttribute PackageAdminDto dto,
                                      @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {

            if (imageFile != null && !imageFile.isEmpty()) {
                try {
                    String base64 = Base64.getEncoder()
                                          .encodeToString(imageFile.getBytes());
                    dto.setImageDataBase64(base64);
                } catch (IOException e) {
                    throw new RuntimeException("Failed to read image file", e);
                }
            }

            return service.update(id, dto);
        }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
