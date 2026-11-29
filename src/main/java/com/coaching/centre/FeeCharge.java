package com.coaching.centre;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity 
public class FeeCharge {
    @Id
    @Positive (message = "Id must be positive")
    private int id;
    @Positive (message = "Enrolment must be positive")
    private  int enrolmentId;
    @NotNull (message = "Cyclestart is required")
    private LocalDate cycleStart;
    @NotNull (message = "CycleEnd is required")
    private LocalDate cycleEnd;
    @NotNull(message = "Amount is required")
     @Positive (message = "Amount must be positive")
    private BigDecimal amount;

    public FeeCharge(){

    }
    public FeeCharge(int id,int enrolmentId,LocalDate cycleStart, LocalDate cycleEnd,BigDecimal amount){
        this.id=id;
        this.enrolmentId=enrolmentId;
        this.cycleStart=cycleStart;
        this.cycleEnd=cycleEnd;
        this.amount=amount;
    }
    public int getId(){
        return id;
    }
    public int getEnrolmentId(){
        return enrolmentId;
    }
    public LocalDate getCycleStart(){
        return cycleStart;
    }
    public LocalDate getCycleEnd(){
        return cycleEnd;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public void setId(int id){
        this.id=id;
    }
    public void setEnrolmentId(int enrolmentId){
        this.enrolmentId=enrolmentId;
    }
    public void setCycleStart(LocalDate cycleStart){
        this.cycleStart=cycleStart;
    }
    public  void setCycleEnd(LocalDate cycleEnd){
        this.cycleEnd=cycleEnd;
    }
    public void setAmount(BigDecimal amount){
        this.amount=amount;
    }
     @JsonIgnore 
        @AssertTrue (message = "Cycle end must be after cycle start")
        public boolean isCycleValid(){
            if(cycleStart==null || cycleEnd== null){
                return true;
            }
            return cycleEnd.isAfter(cycleStart);
        }
}
