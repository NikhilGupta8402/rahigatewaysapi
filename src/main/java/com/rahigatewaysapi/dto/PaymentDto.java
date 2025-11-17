package com.rahigatewaysapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentDto {
    private Integer paymentID;
    private Integer bookingID;
    private LocalDate paymentDate;
    private BigDecimal amount;
    private String paymentMethod;
    private String paymentStatus;
    private String transactionId;
    // getters/setters...
    public Integer getPaymentID(){return paymentID;} public void setPaymentID(Integer i){this.paymentID=i;}
    public Integer getBookingID(){return bookingID;} public void setBookingID(Integer i){this.bookingID=i;}
    public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate d){this.paymentDate=d;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){this.amount=a;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String p){this.paymentMethod=p;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String s){this.paymentStatus=s;}
    public String getTransactionId(){return transactionId;} public void setTransactionId(String t){this.transactionId=t;}
}
