package com.rahigatewaysapi.dto;

public class UserRegistrationDto {
    private Integer userID;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;
    // getters/setters
    public Integer getUserID(){return userID;} public void setUserID(Integer i){this.userID=i;}
    public String getFirstName(){return firstName;} public void setFirstName(String s){this.firstName=s;}
    public String getLastName(){return lastName;} public void setLastName(String s){this.lastName=s;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getPassword(){return password;} public void setPassword(String p){this.password=p;}
    public String getRole(){return role;} public void setRole(String r){this.role=r;}
}
