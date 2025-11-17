package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "packages")
public class PackageEntity {
    @Id
    @Column(length = 100)
    private String packageID; // manual string PK

    @Column(length = 100)
    private String packageName;

    @Column(length = 1000)
    private String description;

    @Column(precision = 10, scale = 2)
    private BigDecimal cost;
    @Column(length = 300)
    private String imageUrl;

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }


    // getters/setters
    public String getPackageID(){return packageID;} public void setPackageID(String id){this.packageID=id;}
    public String getPackageName(){return packageName;} public void setPackageName(String n){this.packageName=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public BigDecimal getCost(){return cost;} public void setCost(BigDecimal c){this.cost=c;}
}
