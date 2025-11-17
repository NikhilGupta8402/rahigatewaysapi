package com.rahigatewaysapi.dto;

import java.math.BigDecimal;

public class BookingRequestUser {

    private Integer tourID;
    private String packageID;
    private Integer promotionID;

    private Integer numberOfSeats;
    private BigDecimal totalAmount;

    private String phone; // User enters phone during booking

	public Integer getTourID() {
		return tourID;
	}

	public void setTourID(Integer tourID) {
		this.tourID = tourID;
	}

	public String getPackageID() {
		return packageID;
	}

	public void setPackageID(String packageID) {
		this.packageID = packageID;
	}

	public Integer getPromotionID() {
		return promotionID;
	}

	public void setPromotionID(Integer promotionID) {
		this.promotionID = promotionID;
	}

	public Integer getNumberOfSeats() {
		return numberOfSeats;
	}

	public void setNumberOfSeats(Integer numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

    
    // getters & setters
}
