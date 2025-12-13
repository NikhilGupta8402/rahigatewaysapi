package com.rahigatewaysapi.dto;

import java.math.BigDecimal;
import java.util.List;

public class PackageAdminDto {

    private String packageID;
    private String packageName;
    private String description;
    private BigDecimal cost;

    // ⬇ Base64-encoded image string from UI
    private String imageDataBase64;

    private List<Integer> destinationIds;
    private List<String> destinationNames;

    public String getPackageID() {
        return packageID;
    }

    public void setPackageID(String packageID) {
        this.packageID = packageID;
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

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public String getImageDataBase64() {
        return imageDataBase64;
    }

    public void setImageDataBase64(String imageDataBase64) {
        this.imageDataBase64 = imageDataBase64;
    }

    public List<Integer> getDestinationIds() {
        return destinationIds;
    }

    public void setDestinationIds(List<Integer> destinationIds) {
        this.destinationIds = destinationIds;
    }

    public List<String> getDestinationNames() {
        return destinationNames;
    }

    public void setDestinationNames(List<String> destinationNames) {
        this.destinationNames = destinationNames;
    }
}
