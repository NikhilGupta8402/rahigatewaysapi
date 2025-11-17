package com.rahigatewaysapi.dto;

import lombok.*;
import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PromotionDto {
    private Integer promotionID;
    private String promotionName;
    private String description;
    private java.math.BigDecimal discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;
	public Integer getPromotionID() {
		return promotionID;
	}
	public void setPromotionID(Integer promotionID) {
		this.promotionID = promotionID;
	}
	public String getPromotionName() {
		return promotionName;
	}
	public void setPromotionName(String promotionName) {
		this.promotionName = promotionName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public java.math.BigDecimal getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(java.math.BigDecimal discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
    
}
