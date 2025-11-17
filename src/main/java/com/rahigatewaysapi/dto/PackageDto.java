package com.rahigatewaysapi.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PackageDto {
    private Integer packageID;
    private Integer tourID;
    private String packageName;
    private String description;
    private java.math.BigDecimal cost;
	public Integer getPackageID() {
		return packageID;
	}
	public void setPackageID(Integer packageID) {
		this.packageID = packageID;
	}
	public Integer getTourID() {
		return tourID;
	}
	public void setTourID(Integer tourID) {
		this.tourID = tourID;
	}
	public String getPackageName() {
		return packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public java.math.BigDecimal getCost() {
		return cost;
	}
	public void setCost(java.math.BigDecimal cost) {
		this.cost = cost;
	}
    
}
