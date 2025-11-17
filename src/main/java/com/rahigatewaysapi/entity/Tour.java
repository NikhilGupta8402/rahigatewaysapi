package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tours")
public class Tour {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tourID;

    @Column(length = 100) private String tourName;
    @Column(length = 1000) private String description;

    @ManyToOne @JoinColumn(name = "destinationID", nullable = false)
    private Destination destination;

    private LocalDate startDate;
    private LocalDate endDate;

    @Column(precision = 12, scale = 2)
    private BigDecimal price;

    private Integer maxCapacity;

    @Column(length = 10) private String availabilityStatus;

    @Column(length = 300)
    private String imageUrl;

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    // getters/setters...
    public Integer getTourID(){return tourID;} public void setTourID(Integer id){this.tourID=id;}
    public String getTourName(){return tourName;} public void setTourName(String n){this.tourName=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public Destination getDestination(){return destination;} public void setDestination(Destination d){this.destination=d;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate d){this.startDate=d;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate d){this.endDate=d;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal p){this.price=p;}
    public Integer getMaxCapacity(){return maxCapacity;} public void setMaxCapacity(Integer m){this.maxCapacity=m;}
    public String getAvailabilityStatus(){return availabilityStatus;} public void setAvailabilityStatus(String a){this.availabilityStatus=a;}
}
