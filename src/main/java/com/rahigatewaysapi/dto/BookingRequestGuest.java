package com.rahigatewaysapi.dto;

import java.math.BigDecimal;

public class BookingRequestGuest {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    private Integer tourID;
    private String packageID;
    private Integer promotionID;

    private Integer numberOfSeats;
    private BigDecimal totalAmount;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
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

    // getters & setters
    
}
