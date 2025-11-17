package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.Promotion;
import com.rahigatewaysapi.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionService {

	@Autowired
    PromotionRepository repo;

    public List<Promotion> getAll() { return repo.findAll(); }

    public Promotion create(Promotion p) { return repo.save(p); }

    public Promotion update(Integer id, Promotion p) {
        Promotion old = repo.findById(id).orElseThrow();
        old.setPromotionName(p.getPromotionName());
        old.setDescription(p.getDescription());
        old.setDiscountPercentage(p.getDiscountPercentage());
        return repo.save(old);
    }

    public void delete(Integer id) { repo.deleteById(id); }
}
