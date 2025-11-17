package com.rahigatewaysapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahigatewaysapi.entity.PackageEntity;

import java.util.List;

@Repository
public interface PackageRepository extends JpaRepository<PackageEntity, String> {
    List<PackageEntity> findByPackageName(String name);
}
