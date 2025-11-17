package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.entity.Destination;
import com.rahigatewaysapi.service.DestinationService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    DestinationService service;
    @Autowired
    public DestinationController(DestinationService service) {
		this.service = service;
	}

    @GetMapping("/all")
    public List<Destination> all() {
        return service.getAll();
    }
}
