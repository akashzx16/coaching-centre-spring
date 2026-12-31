package com.coaching.centre;


import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.persistence.GenerationType;

@Entity

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message = "Student Id is required")
    @Positive(message = "Student Id must be positive")
    private Integer studentId;


    @NotNull(message = "Amount is Required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "Payment Date is required")
    @PastOrPresent(message = "Payment date cannot be in the future")
    private LocalDate paymentDate;

    @NotNull(message = "Payment method is required")
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    public Payment(){

    }
    public Payment(Integer studentId, BigDecimal amount, LocalDate paymentDate, PaymentMethod paymentMethod){
        this.studentId=studentId;
        this.amount=amount;
        this.paymentDate=paymentDate;
        this.paymentMethod=paymentMethod;

    }
    public Integer getId(){
        return id;
    }
    public Integer getStudentId(){
        return studentId;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public LocalDate getPaymentDate(){
        return paymentDate;
    }
    public PaymentMethod getPaymentMethod(){
        return paymentMethod;
    }

    public void setStudentId(Integer studentId){
        this.studentId=studentId;
    }

    public void setAmount(BigDecimal amount){
        this.amount=amount;
    }

    public void setPaymentDate(LocalDate paymentDate){
        this.paymentDate=paymentDate;
    }
    public void setPaymentMethod(PaymentMethod paymentMethod){
        this.paymentMethod=paymentMethod;
    }


}
