package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.Destination;
import com.rahigatewaysapi.repository.DestinationRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DestinationService {

	@Autowired
    DestinationRepository repo;

    public List<Destination> getAll() {
        return repo.findAll();
    }

    public Destination create(Destination d) {
        return repo.save(d);
    }

    public Destination update(Integer id, Destination d) {
        Destination old = repo.findById(id).orElseThrow();
        old.setCountry(d.getCountry());
        old.setCity(d.getCity());
        old.setDescription(d.getDescription());
        return repo.save(old);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
