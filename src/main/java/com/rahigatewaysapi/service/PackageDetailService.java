package com.rahigatewaysapi.service;

import com.rahigatewaysapi.dto.PackageDetailDto;
import com.rahigatewaysapi.entity.PackageDetail;
import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.entity.TourGalleryImage;
import com.rahigatewaysapi.entity.TourHighlight;
import com.rahigatewaysapi.entity.TourInclude;
import com.rahigatewaysapi.entity.TourItineraryDay;
import com.rahigatewaysapi.entity.TourFaq;
import com.rahigatewaysapi.repository.PackageDetailRepository;
import com.rahigatewaysapi.repository.PackageRepository;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class PackageDetailService {

    private final PackageDetailRepository repo;
    private final PackageRepository packageRepo;

    public PackageDetailService(PackageDetailRepository repo,
                                PackageRepository packageRepo) {
        this.repo = repo;
        this.packageRepo = packageRepo;
    }

    // ========= PUBLIC (frontend) READ =========

    public PackageDetailDto getByPackageId(String packageId) {
        PackageDetail detail = repo.findByPkg_PackageID(packageId)
                .orElseThrow(() -> new RuntimeException("Package detail not found for: " + packageId));
        return toDto(detail);
    }

    // ========= ADMIN CRUD =========

    // List all details (for admin table)
    public List<PackageDetailDto> getAllDetails() {
        return repo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Get detail for a specific package (admin)
    public PackageDetailDto getAdminByPackageId(String packageId) {
        return getByPackageId(packageId);
    }

    // Create detail for a package (one-to-one, so only if not exists)
    public PackageDetailDto createForPackage(String packageId, PackageDetailDto dto) {
        if (repo.findByPkg_PackageID(packageId).isPresent()) {
            throw new RuntimeException("Detail already exists for package: " + packageId);
        }

        PackageEntity pkg = packageRepo.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found: " + packageId));

        PackageDetail detail = new PackageDetail();
        detail.setPkg(pkg);

        applyDtoToEntity(dto, detail);

        PackageDetail saved = repo.save(detail);
        return toDto(saved);
    }

    // Update detail for a package
    public PackageDetailDto updateForPackage(String packageId, PackageDetailDto dto) {
        PackageDetail detail = repo.findByPkg_PackageID(packageId)
                .orElseThrow(() -> new RuntimeException("Package detail not found for: " + packageId));

        applyDtoToEntity(dto, detail);

        PackageDetail saved = repo.save(detail);
        return toDto(saved);
    }

    // Delete detail for a package
    public void deleteForPackage(String packageId) {
        PackageDetail detail = repo.findByPkg_PackageID(packageId)
                .orElseThrow(() -> new RuntimeException("Package detail not found for: " + packageId));
        repo.delete(detail);
    }

    // ========= MAPPING: ENTITY -> DTO =========

    private PackageDetailDto toDto(PackageDetail detail) {
        PackageDetailDto dto = new PackageDetailDto();

        dto.setPackageId(detail.getPkg().getPackageID());
        dto.setTourTitle(detail.getHeroTitle());
        dto.setLocation(detail.getLocation());
        dto.setDurationLabel(detail.getDurationLabel());
        dto.setRating(detail.getRating());
        dto.setRatingCount(detail.getRatingCount());
        dto.setPricePerPerson(detail.getPricePerPerson());

        if (detail.getPricePerPerson() != null) {
            long thousands = detail.getPricePerPerson().longValue() / 1000;
            dto.setPriceLabel(thousands + "K ");
        }

        // main image: byte[] -> Base64
        if (detail.getMainImageData() != null && detail.getMainImageData().length > 0) {
            String base64Main = Base64.getEncoder().encodeToString(detail.getMainImageData());
            dto.setMainImage(base64Main);
        } else {
            dto.setMainImage(null);
        }

        dto.setOverviewText(detail.getOverviewText());

        // highlights
        List<String> highlights = detail.getHighlights()
                .stream()
                .map(TourHighlight::getText)
                .collect(Collectors.toList());
        dto.setHighlights(highlights);

        // includes
        List<String> includes = detail.getIncludes()
                .stream()
                .map(TourInclude::getText)
                .collect(Collectors.toList());
        dto.setIncludes(includes);

        // not-includes from TEXT (newline separated)
        if (detail.getNotIncludesText() != null && !detail.getNotIncludesText().isBlank()) {
            List<String> notIncludes = List.of(detail.getNotIncludesText().split("\\r?\\n"))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            dto.setNotIncludes(notIncludes);
        } else {
            dto.setNotIncludes(List.of());
        }

        // gallery images: byte[] -> Base64 list, sort by sortOrder (nulls last)
        List<String> gallery = detail.getGalleryImages()
                .stream()
                .sorted(Comparator.comparingInt(img ->
                        img.getSortOrder() != null ? img.getSortOrder() : Integer.MAX_VALUE
                ))
                .map(img -> {
                    if (img.getImageData() != null && img.getImageData().length > 0) {
                        return Base64.getEncoder().encodeToString(img.getImageData());
                    } else {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        dto.setGalleryImages(gallery);

        // itinerary
        List<PackageDetailDto.ItineraryDayDto> itinerary = detail.getItineraryDays()
                .stream()
                .sorted(Comparator.comparingInt(d -> d.getSortOrder() != null ? d.getSortOrder() : 0))
                .map(this::toItineraryDto)
                .collect(Collectors.toList());
        dto.setItinerary(itinerary);

        // faqs
        List<PackageDetailDto.FaqDto> faqDtos = detail.getFaqs()
                .stream()
                .map(this::toFaqDto)
                .collect(Collectors.toList());
        dto.setFaqs(faqDtos);

        return dto;
    }

    private PackageDetailDto.ItineraryDayDto toItineraryDto(TourItineraryDay day) {
        PackageDetailDto.ItineraryDayDto d = new PackageDetailDto.ItineraryDayDto();
        d.setDay(day.getDayLabel());
        d.setTitle(day.getTitle());
        d.setDescription(day.getDescription());
        return d;
    }

    private PackageDetailDto.FaqDto toFaqDto(TourFaq f) {
        PackageDetailDto.FaqDto dto = new PackageDetailDto.FaqDto();
        dto.setQuestion(f.getQuestion());
        dto.setAnswer(f.getAnswer());
        return dto;
    }

    // ========= MAPPING: DTO -> ENTITY (for admin create/update) =========

    private void applyDtoToEntity(PackageDetailDto dto, PackageDetail detail) {
        // basic fields
        detail.setHeroTitle(dto.getTourTitle());
        detail.setLocation(dto.getLocation());
        detail.setDurationLabel(dto.getDurationLabel());
        detail.setRating(dto.getRating());
        detail.setRatingCount(dto.getRatingCount());
        detail.setPricePerPerson(dto.getPricePerPerson());
        detail.setOverviewText(dto.getOverviewText());

        // main image: Base64 -> byte[]
        if (dto.getMainImage() != null && !dto.getMainImage().isBlank()) {
            byte[] data = Base64.getDecoder().decode(dto.getMainImage());
            detail.setMainImageData(data);
        }

        // not-includes: list -> TEXT
        if (dto.getNotIncludes() != null && !dto.getNotIncludes().isEmpty()) {
            String joined = dto.getNotIncludes()
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.joining("\n"));
            detail.setNotIncludesText(joined);
        } else {
            detail.setNotIncludesText(null);
        }

        // highlights
        detail.getHighlights().clear();
        if (dto.getHighlights() != null) {
            dto.getHighlights().stream()
                    .map(s -> s == null ? "" : s.trim())
                    .filter(s -> !s.isEmpty())
                    .forEach(text -> {
                        TourHighlight h = new TourHighlight();
                        h.setPackageDetail(detail);
                        h.setText(text);
                        detail.getHighlights().add(h);
                    });
        }

        // includes
        detail.getIncludes().clear();
        if (dto.getIncludes() != null) {
            dto.getIncludes().stream()
                    .map(s -> s == null ? "" : s.trim())
                    .filter(s -> !s.isEmpty())
                    .forEach(text -> {
                        TourInclude inc = new TourInclude();
                        inc.setPackageDetail(detail);
                        inc.setText(text);
                        detail.getIncludes().add(inc);
                    });
        }

        // gallery images
        detail.getGalleryImages().clear();
        if (dto.getGalleryImages() != null) {
            int index = 0;
            for (String imgBase64 : dto.getGalleryImages()) {
                if (imgBase64 == null || imgBase64.isBlank()) continue;
                TourGalleryImage img = new TourGalleryImage();
                img.setPackageDetail(detail);
                img.setSortOrder(index++);
                img.setImageData(Base64.getDecoder().decode(imgBase64));
                detail.getGalleryImages().add(img);
            }
        }

        // itinerary
        detail.getItineraryDays().clear();
        if (dto.getItinerary() != null) {
            int index = 0;
            for (PackageDetailDto.ItineraryDayDto dayDto : dto.getItinerary()) {
                TourItineraryDay day = new TourItineraryDay();
                day.setPackageDetail(detail);
                day.setDayLabel(dayDto.getDay());
                day.setTitle(dayDto.getTitle());
                day.setDescription(dayDto.getDescription());
                day.setSortOrder(index++);
                detail.getItineraryDays().add(day);
            }
        }

        // faqs
        detail.getFaqs().clear();
        if (dto.getFaqs() != null) {
            for (PackageDetailDto.FaqDto faqDto : dto.getFaqs()) {
                TourFaq faq = new TourFaq();
                faq.setPackageDetail(detail);
                faq.setQuestion(faqDto.getQuestion());
                faq.setAnswer(faqDto.getAnswer());
                detail.getFaqs().add(faq);
            }
        }
    }
}
