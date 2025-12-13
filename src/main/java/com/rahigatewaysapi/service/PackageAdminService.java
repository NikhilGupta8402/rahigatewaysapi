package com.rahigatewaysapi.service;

import com.rahigatewaysapi.dto.PackageAdminDto;
import com.rahigatewaysapi.entity.Destination;
import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.repository.DestinationRepository;
import com.rahigatewaysapi.repository.PackageRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Base64;

@Service
public class PackageAdminService {

    private final PackageRepository packageRepo;
    private final DestinationRepository destinationRepo;

    public PackageAdminService(PackageRepository packageRepo,
                               DestinationRepository destinationRepo) {
        this.packageRepo = packageRepo;
        this.destinationRepo = destinationRepo;
    }

    public List<PackageAdminDto> getAll() {
        return packageRepo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public PackageAdminDto getOne(String id) {
        PackageEntity entity = packageRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Package not found: " + id));
        return toDto(entity);
    }

    public PackageAdminDto create(PackageAdminDto dto) {
        if (dto.getPackageID() == null || dto.getPackageID().isBlank()) {
            throw new RuntimeException("packageID is required");
        }

        if (packageRepo.existsById(dto.getPackageID())) {
            throw new RuntimeException("Package with ID already exists: " + dto.getPackageID());
        }

        PackageEntity entity = new PackageEntity();
        applyDtoToEntity(dto, entity);
        PackageEntity saved = packageRepo.save(entity);
        return toDto(saved);
    }

    public PackageAdminDto update(String id, PackageAdminDto dto) {
        PackageEntity entity = packageRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Package not found: " + id));

        // we keep primary key as is, ignore dto.packageID changes
        applyDtoToEntity(dto, entity);
        PackageEntity saved = packageRepo.save(entity);
        return toDto(saved);
    }

    public void delete(String id) {
        packageRepo.deleteById(id);
    }

    // ---------------- mapping helpers ----------------

    private PackageAdminDto toDto(PackageEntity e) {
        PackageAdminDto dto = new PackageAdminDto();
        dto.setPackageID(e.getPackageID());
        dto.setPackageName(e.getPackageName());
        dto.setDescription(e.getDescription());
        dto.setCost(e.getCost());

        // convert image byte[] -> Base64 string
        if (e.getImageData() != null && e.getImageData().length > 0) {
            String base64 = Base64.getEncoder().encodeToString(e.getImageData());
            dto.setImageDataBase64(base64);
        } else {
            dto.setImageDataBase64(null);
        }

        if (e.getDestinations() != null && !e.getDestinations().isEmpty()) {
            dto.setDestinationIds(
                    e.getDestinations()
                            .stream()
                            .map(Destination::getDestinationID)
                            .collect(Collectors.toList())
            );
            dto.setDestinationNames(
                    e.getDestinations()
                            .stream()
                            .map(d -> d.getCity() + ", " + d.getCountry())
                            .collect(Collectors.toList())
            );
        } else {
            dto.setDestinationIds(List.of());
            dto.setDestinationNames(List.of());
        }

        return dto;
    }

    private void applyDtoToEntity(PackageAdminDto dto, PackageEntity entity) {
        if (entity.getPackageID() == null) {
            // only set once for new entities
            entity.setPackageID(dto.getPackageID());
        }

        entity.setPackageName(dto.getPackageName());
        entity.setDescription(dto.getDescription());
        entity.setCost(dto.getCost());

        // Base64 -> byte[]
        if (dto.getImageDataBase64() != null && !dto.getImageDataBase64().isBlank()) {
            byte[] data = Base64.getDecoder().decode(dto.getImageDataBase64());
            entity.setImageData(data);
        }
        // if null/blank, we KEEP existing imageData (no overwrite)

        if (dto.getDestinationIds() != null) {
            List<Destination> destList = destinationRepo.findAllById(dto.getDestinationIds());
            entity.setDestinations(new HashSet<>(destList));
        } else {
            entity.setDestinations(Collections.emptySet());
        }
    }
}
