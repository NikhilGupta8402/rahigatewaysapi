package com.rahigatewaysapi.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DestinationDto {
    private Integer destinationID;
    private String country;
    private String city;
    private String description;
    private String imageURL;
	public Integer getDestinationID() {
		return destinationID;
	}
	public void setDestinationID(Integer destinationID) {
		this.destinationID = destinationID;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageURL() {
		return imageURL;
	}
	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}
    
}
