package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingID;

    @ManyToOne @JoinColumn(name = "customerID", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "tourID", nullable = false)
    private Tour tour;

    @ManyToOne @JoinColumn(name = "packageID")
    private PackageEntity packageEntity;

    @ManyToOne @JoinColumn(name = "promotionID")
    private Promotion promotion;

    private LocalDate bookingDate;
    private Integer numberOfSeats;

    @Column(precision = 12, scale = 2)
    private BigDecimal totalAmount;

    // getters/setters...
    public Integer getBookingID(){return bookingID;} public void setBookingID(Integer id){this.bookingID=id;}
    public Customer getCustomer(){return customer;} public void setCustomer(Customer c){this.customer=c;}
    public Tour getTour(){return tour;} public void setTour(Tour t){this.tour=t;}
    public PackageEntity getPackageEntity(){return packageEntity;} public void setPackageEntity(PackageEntity p){this.packageEntity=p;}
    public Promotion getPromotion(){return promotion;} public void setPromotion(Promotion p){this.promotion=p;}
    public LocalDate getBookingDate(){return bookingDate;} public void setBookingDate(LocalDate d){this.bookingDate=d;}
    public Integer getNumberOfSeats(){return numberOfSeats;} public void setNumberOfSeats(Integer n){this.numberOfSeats=n;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal t){this.totalAmount=t;}
}
