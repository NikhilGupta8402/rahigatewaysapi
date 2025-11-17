package com.rahigatewaysapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerID;

    @Column(length = 100, nullable = false)
    private String firstName;

    @Column(length = 100)
    private String lastName;

    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @Column(length = 15)
    private String phone;

    // getters & setters...
    // (generate or keep manual)
    public Integer getCustomerID(){return customerID;}
    public void setCustomerID(Integer id){this.customerID=id;}
    public String getFirstName(){return firstName;} public void setFirstName(String s){this.firstName=s;}
    public String getLastName(){return lastName;} public void setLastName(String s){this.lastName=s;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getPhone(){return phone;} public void setPhone(String p){this.phone=p;}
}
