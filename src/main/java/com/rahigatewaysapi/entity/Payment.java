package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer paymentID;

    @ManyToOne @JoinColumn(name = "bookingID", nullable = false)
    private Booking booking;

    private LocalDate paymentDate;

    @Column(precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(length = 100)
    private String paymentMethod;

    @Column(length = 50)
    private String paymentStatus;

    @Column(length = 100)
    private String transactionId;

    // getters/setters...
    public Integer getPaymentID(){return paymentID;} public void setPaymentID(Integer id){this.paymentID=id;}
    public Booking getBooking(){return booking;} public void setBooking(Booking b){this.booking=b;}
    public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate d){this.paymentDate=d;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){this.amount=a;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String p){this.paymentMethod=p;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String s){this.paymentStatus=s;}
    public String getTransactionId(){return transactionId;} public void setTransactionId(String t){this.transactionId=t;}
}
