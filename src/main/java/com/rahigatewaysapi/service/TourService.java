package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.Tour;
import com.rahigatewaysapi.repository.TourRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TourService {

	@Autowired
    TourRepository repo;

    public List<Tour> getAll() { return repo.findAll(); }

    public Tour create(Tour t) { return repo.save(t); }

    public Tour update(Integer id, Tour t) {
        Tour old = repo.findById(id).orElseThrow();
        old.setTourName(t.getTourName());
        old.setDescription(t.getDescription());
        old.setDestination(t.getDestination());
        old.setStartDate(t.getStartDate());
        old.setEndDate(t.getEndDate());
        old.setPrice(t.getPrice());
        old.setMaxCapacity(t.getMaxCapacity());
        old.setAvailabilityStatus(t.getAvailabilityStatus());
        return repo.save(old);
    }

    public void delete(Integer id) { repo.deleteById(id); }

    public Tour uploadImage(Integer id, String imageUrl) {
        Tour t = repo.findById(id).orElseThrow();
        t.setImageUrl(imageUrl);
        return repo.save(t);
    }
}
