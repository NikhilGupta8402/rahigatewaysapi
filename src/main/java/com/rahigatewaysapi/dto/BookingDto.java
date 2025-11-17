package com.rahigatewaysapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingDto {
    private Integer bookingID;
    private Integer customerID;
    private Integer tourID;
    private String packageID;
    private Integer promotionID;
    private LocalDate bookingDate;
    private Integer numberOfSeats;
    private BigDecimal totalAmount;
    // getters/setters...
    public Integer getBookingID(){return bookingID;} public void setBookingID(Integer i){this.bookingID=i;}
    public Integer getCustomerID(){return customerID;} public void setCustomerID(Integer i){this.customerID=i;}
    public Integer getTourID(){return tourID;} public void setTourID(Integer i){this.tourID=i;}
    public String getPackageID(){return packageID;} public void setPackageID(String s){this.packageID=s;}
    public Integer getPromotionID(){return promotionID;} public void setPromotionID(Integer i){this.promotionID=i;}
    public LocalDate getBookingDate(){return bookingDate;} public void setBookingDate(LocalDate d){this.bookingDate=d;}
    public Integer getNumberOfSeats(){return numberOfSeats;} public void setNumberOfSeats(Integer n){this.numberOfSeats=n;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal b){this.totalAmount=b;}
}
