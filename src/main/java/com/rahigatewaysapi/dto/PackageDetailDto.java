package com.rahigatewaysapi.dto;

import java.math.BigDecimal;
import java.util.List;

public class PackageDetailDto {

    private String packageId;      // slug like "goa-7-days"
    private String tourTitle;
    private String location;
    private String durationLabel;
    private Double rating;
    private Integer ratingCount;
    private BigDecimal pricePerPerson;
    private String priceLabel;

    // ⬇ mainImage: Base64 string (previously URL)
    private String mainImage;

    // ⬇ galleryImages: list of Base64 strings
    private List<String> galleryImages;

    private String overviewText;
    private List<String> highlights;
    private List<String> includes;
    private List<String> notIncludes;
    private List<ItineraryDayDto> itinerary;
    private List<FaqDto> faqs;

    // ---------- getters / setters ----------

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public String getTourTitle() {
        return tourTitle;
    }

    public void setTourTitle(String tourTitle) {
        this.tourTitle = tourTitle;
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

    public String getPriceLabel() {
        return priceLabel;
    }

    public void setPriceLabel(String priceLabel) {
        this.priceLabel = priceLabel;
    }

    public String getMainImage() {
        return mainImage;
    }

    public void setMainImage(String mainImage) {
        this.mainImage = mainImage;
    }

    public List<String> getGalleryImages() {
        return galleryImages;
    }

    public void setGalleryImages(List<String> galleryImages) {
        this.galleryImages = galleryImages;
    }

    public String getOverviewText() {
        return overviewText;
    }

    public void setOverviewText(String overviewText) {
        this.overviewText = overviewText;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    public void setHighlights(List<String> highlights) {
        this.highlights = highlights;
    }

    public List<String> getIncludes() {
        return includes;
    }

    public void setIncludes(List<String> includes) {
        this.includes = includes;
    }

    public List<String> getNotIncludes() {
        return notIncludes;
    }

    public void setNotIncludes(List<String> notIncludes) {
        this.notIncludes = notIncludes;
    }

    public List<ItineraryDayDto> getItinerary() {
        return itinerary;
    }

    public void setItinerary(List<ItineraryDayDto> itinerary) {
        this.itinerary = itinerary;
    }

    public List<FaqDto> getFaqs() {
        return faqs;
    }

    public void setFaqs(List<FaqDto> faqs) {
        this.faqs = faqs;
    }

    public static class ItineraryDayDto {
        private String day;
        private String title;
        private String description;

        public String getDay() {
            return day;
        }

        public void setDay(String day) {
            this.day = day;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    public static class FaqDto {
        private String question;
        private String answer;

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }

        public String getAnswer() {
            return answer;
        }

        public void setAnswer(String answer) {
            this.answer = answer;
        }
    }
}
