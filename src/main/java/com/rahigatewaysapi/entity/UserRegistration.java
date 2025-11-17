package com.rahigatewaysapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_registration")
public class UserRegistration {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userID;

    @Column(length = 100)
    private String firstName;

    @Column(length = 100)
    private String lastName;

    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @Column(length = 255, nullable = false)
    private String password;

    @Column(length = 20)
    private String role;

    // getters/setters
    public Integer getUserID(){return userID;} public void setUserID(Integer id){this.userID=id;}
    public String getFirstName(){return firstName;} public void setFirstName(String n){this.firstName=n;}
    public String getLastName(){return lastName;} public void setLastName(String n){this.lastName=n;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getPassword(){return password;} public void setPassword(String p){this.password=p;}
    public String getRole(){return role;} public void setRole(String r){this.role=r;}
}
