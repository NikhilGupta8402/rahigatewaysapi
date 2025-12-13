package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "package_details")
public class PackageDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer packageDetailId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id", referencedColumnName = "packageID", nullable = false, unique = true)
    private PackageEntity pkg;

    @Column(length = 500)
    private String heroTitle;

    @Column(length = 200)
    private String location;

    @Column(length = 100)
    private String durationLabel;

    private Double rating;

    private Integer ratingCount;

    @Column(precision = 12, scale = 2)
    private BigDecimal pricePerPerson;

    // 🔁 REPLACED mainImageUrl with BLOB
    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "main_image_data", columnDefinition = "LONGBLOB")
    private byte[] mainImageData;

    @Column(columnDefinition = "TEXT")
    private String overviewText;

    @Column(name = "not_includes_text", columnDefinition = "TEXT")
    private String notIncludesText;

    @OneToMany(mappedBy = "packageDetail", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TourHighlight> highlights = new ArrayList<>();

    @OneToMany(mappedBy = "packageDetail", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TourInclude> includes = new ArrayList<>();

    @OneToMany(mappedBy = "packageDetail", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TourGalleryImage> galleryImages = new ArrayList<>();

    @OneToMany(mappedBy = "packageDetail", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TourItineraryDay> itineraryDays = new ArrayList<>();

    @OneToMany(mappedBy = "packageDetail", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TourFaq> faqs = new ArrayList<>();

    // ---------- getters / setters ----------

    public Integer getPackageDetailId() {
        return packageDetailId;
    }

    public void setPackageDetailId(Integer packageDetailId) {
        this.packageDetailId = packageDetailId;
    }

    public PackageEntity getPkg() {
        return pkg;
    }

    public void setPkg(PackageEntity pkg) {
        this.pkg = pkg;
    }

    public String getHeroTitle() {
        return heroTitle;
    }

    public void setHeroTitle(String heroTitle) {
        this.heroTitle = heroTitle;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDurationLabel() {
        return durationLabel;
    }

    public void setDurationLabel(String durationLabel) {
        this.durationLabel = durationLabel;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Integer getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(Integer ratingCount) {
        this.ratingCount = ratingCount;
    }

    public BigDecimal getPricePerPerson() {
        return pricePerPerson;
    }

    public void setPricePerPerson(BigDecimal pricePerPerson) {
        this.pricePerPerson = pricePerPerson;
    }

    public byte[] getMainImageData() {
        return mainImageData;
    }

    public void setMainImageData(byte[] mainImageData) {
        this.mainImageData = mainImageData;
    }

    public String getOverviewText() {
        return overviewText;
    }

    public void setOverviewText(String overviewText) {
        this.overviewText = overviewText;
    }

    public String getNotIncludesText() {
        return notIncludesText;
    }

    public void setNotIncludesText(String notIncludesText) {
        this.notIncludesText = notIncludesText;
    }

    public List<TourHighlight> getHighlights() {
        return highlights;
    }

    public void setHighlights(List<TourHighlight> highlights) {
        this.highlights = highlights;
    }

    public List<TourInclude> getIncludes() {
        return includes;
    }

    public void setIncludes(List<TourInclude> includes) {
        this.includes = includes;
    }

    public List<TourGalleryImage> getGalleryImages() {
        return galleryImages;
    }

    public void setGalleryImages(List<TourGalleryImage> galleryImages) {
        this.galleryImages = galleryImages;
    }

    public List<TourItineraryDay> getItineraryDays() {
        return itineraryDays;
    }

    public void setItineraryDays(List<TourItineraryDay> itineraryDays) {
        this.itineraryDays = itineraryDays;
    }

    public List<TourFaq> getFaqs() {
        return faqs;
    }

    public void setFaqs(List<TourFaq> faqs) {
        this.faqs = faqs;
    }
}
