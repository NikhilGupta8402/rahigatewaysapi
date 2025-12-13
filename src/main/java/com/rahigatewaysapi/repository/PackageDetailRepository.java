package com.rahigatewaysapi.repository;

import com.rahigatewaysapi.entity.PackageDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PackageDetailRepository extends JpaRepository<PackageDetail, Integer> {

    // find by package slug (packageID)
    Optional<PackageDetail> findByPkg_PackageID(String packageId);
}
