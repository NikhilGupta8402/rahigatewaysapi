package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.dto.PackageDetailDto;
import com.rahigatewaysapi.service.PackageDetailService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/package-details")
@PreAuthorize("hasRole('ADMIN')")
public class PackageDetailAdminController {

    private final PackageDetailService service;

    public PackageDetailAdminController(PackageDetailService service) {
        this.service = service;
    }

    // GET all details (admin listing)
    @GetMapping("/all")
    public List<PackageDetailDto> all() {
        return service.getAllDetails();
    }

    // GET detail by packageId (admin)
    @GetMapping("/{packageId}")
    public PackageDetailDto getByPackageId(@PathVariable String packageId) {
        return service.getAdminByPackageId(packageId);
    }

    // CREATE detail for a package
    @PostMapping("/create/{packageId}")
    public PackageDetailDto create(@PathVariable String packageId,
                                   @RequestBody PackageDetailDto dto) {
        return service.createForPackage(packageId, dto);
    }

    // UPDATE detail for a package
    @PutMapping("/update/{packageId}")
    public PackageDetailDto update(@PathVariable String packageId,
                                   @RequestBody PackageDetailDto dto) {
        return service.updateForPackage(packageId, dto);
    }

    // DELETE detail for a package
    @DeleteMapping("/delete/{packageId}")
    public void delete(@PathVariable String packageId) {
        service.deleteForPackage(packageId);
    }
}
