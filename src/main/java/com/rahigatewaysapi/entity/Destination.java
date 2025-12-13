package com.rahigatewaysapi.entity;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "destinations")
public class Destination {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer destinationID;

    @Column(length = 100) private String country;
    @Column(length = 100) private String city;
    @Column(length = 1000) private String description;

	public Integer getDestinationID(){return destinationID;} public void setDestinationID(Integer id){this.destinationID=id;}
    public String getCountry(){return country;} public void setCountry(String c){this.country=c;}
    public String getCity(){return city;} public void setCity(String c){this.city=c;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
}
