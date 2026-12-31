package com.coaching.centre;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }


        @GetMapping("/dues/{studentId}")
        public ResponseEntity<BigDecimal> getOutstandingDues(@PathVariable Integer studentId){
            BigDecimal dues = paymentService.calculateOutstandingDues(studentId);
            return ResponseEntity.ok(dues);
        }
}
