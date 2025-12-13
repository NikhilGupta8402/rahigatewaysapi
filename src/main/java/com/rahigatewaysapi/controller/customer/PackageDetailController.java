package com.rahigatewaysapi.controller.customer;

import com.rahigatewaysapi.dto.PackageDetailDto;
import com.rahigatewaysapi.service.PackageDetailService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/packages")
public class PackageDetailController {

    private final PackageDetailService service;

    public PackageDetailController(PackageDetailService service) {
        this.service = service;
    }

    @GetMapping("/{packageId}/detail")
    public PackageDetailDto getDetail(@PathVariable String packageId) {
        return service.getByPackageId(packageId);
    }
}
