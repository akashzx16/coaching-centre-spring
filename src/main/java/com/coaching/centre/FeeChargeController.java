package com.coaching.centre;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/fee-charge")
public class FeeChargeController {
    private final FeeChargeService feeChargeService;
    public FeeChargeController(FeeChargeService feeChargeService){
        this.feeChargeService=feeChargeService;
    }
    @PostMapping ("/generate/{enrolmentId}")
    public ResponseEntity<List<FeeCharge>> generateFeeCharge(@PathVariable int enrolmentId){
        List<FeeCharge> charges = feeChargeService.generateFeeCharges(enrolmentId);

        return ResponseEntity.ok(charges);
    }
    @GetMapping
    public ResponseEntity<List<FeeCharge>> getAllCharges(){
        return ResponseEntity.ok(feeChargeService.getAllFeeCharges());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeeCharge> getFeeChargeById(@PathVariable int id){
        FeeCharge  feeCharge = feeChargeService.getFeeChargeById(id);
        return  ResponseEntity.ok(feeCharge);
    }

    @GetMapping ("/enrolment/{enrolmentId}")
    public ResponseEntity<List<FeeCharge>> getChargeByEnrolmentId(@PathVariable int enrolmentId){
        List<FeeCharge> charges = feeChargeService.getChargesByEnrolmentId(enrolmentId);
        return ResponseEntity.ok(charges);
    }



}
