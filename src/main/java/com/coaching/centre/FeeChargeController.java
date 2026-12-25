package com.coaching.centre;

import java.util.List;

import org.springframework.http.ResponseEntity;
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
}
