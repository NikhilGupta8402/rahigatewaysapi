package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.entity.Promotion;
import com.rahigatewaysapi.service.PromotionService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/promotions")
@PreAuthorize("hasRole('ADMIN')")
public class PromotionAdminController {

    private final PromotionService service;

    @Autowired
    public PromotionAdminController(PromotionService service) {
		this.service = service;
	}
    
    @GetMapping("/all")
    public List<Promotion> all() { return service.getAll(); }

    @PostMapping("/create")
    public Promotion create(@RequestBody Promotion p) { return service.create(p); }

    @PutMapping("/update/{id}")
    public Promotion update(@PathVariable Integer id, @RequestBody Promotion p) {
        return service.update(id, p);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}
