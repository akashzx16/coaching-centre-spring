package com.coaching.centre;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity 
@Table(
    name = "fee_charge",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_fee_charge_enrolment_cycle",
            columnNames = {"enrolment_id", "cycle_start"}
        )
    }
)
public class FeeCharge {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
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
    public FeeCharge(int enrolmentId,LocalDate cycleStart, LocalDate cycleEnd,BigDecimal amount){
        this.enrolmentId=enrolmentId;
        this.cycleStart=cycleStart;
        this.cycleEnd=cycleEnd;
        this.amount=amount;
    }
    public Integer getId(){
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
