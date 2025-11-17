package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "promotions")
public class Promotion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer promotionID;

    @Column(length = 100) private String promotionName;
    @Column(length = 1000) private String description;
    @Column(precision = 5, scale = 2) private BigDecimal discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;

    public Integer getPromotionID(){return promotionID;} public void setPromotionID(Integer id){this.promotionID=id;}
    public String getPromotionName(){return promotionName;} public void setPromotionName(String n){this.promotionName=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public BigDecimal getDiscountPercentage(){return discountPercentage;} public void setDiscountPercentage(BigDecimal p){this.discountPercentage=p;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate d){this.startDate=d;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate d){this.endDate=d;}
}
