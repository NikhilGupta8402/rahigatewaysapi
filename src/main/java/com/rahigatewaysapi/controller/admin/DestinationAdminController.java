package com.rahigatewaysapi.controller.admin;

import com.rahigatewaysapi.entity.Destination;
import com.rahigatewaysapi.service.DestinationService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/destinations")
@PreAuthorize("hasRole('ADMIN')")
public class DestinationAdminController {

    private final DestinationService service;

    @Autowired
    public DestinationAdminController(DestinationService service) {
		this.service = service;
	}
    @GetMapping("/all")
    public List<Destination> all() {
        return service.getAll();
    }

    @PostMapping("/create")
    public Destination create(@RequestBody Destination d) {
        return service.create(d);
    }

    @PutMapping("/update/{id}")
    public Destination update(@PathVariable Integer id, @RequestBody Destination d) {
        return service.update(id, d);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
