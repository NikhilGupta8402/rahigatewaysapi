package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.repository.PackageRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PackageService {

	@Autowired
    PackageRepository repo;

    public List<PackageEntity> getAll() { return repo.findAll(); }

    public PackageEntity create(PackageEntity p) { return repo.save(p); }

    public PackageEntity update(String id, PackageEntity p) {
        PackageEntity old = repo.findById(id).orElseThrow();
        old.setPackageName(p.getPackageName());
        old.setDescription(p.getDescription());
        old.setCost(p.getCost());
        return repo.save(old);
    }

    public void delete(String id) { repo.deleteById(id); }

    public PackageEntity uploadImage(String id, String imageUrl) {
        PackageEntity p = repo.findById(id).orElseThrow();
        p.setImageUrl(imageUrl);
        return repo.save(p);
    }
}
