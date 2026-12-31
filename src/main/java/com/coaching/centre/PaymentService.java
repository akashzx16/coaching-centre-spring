package com.coaching.centre;

import java.math.BigDecimal;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final StudentRepository studentRepository;
    private final EnrolmentRepository enrolmentRepository;
    private final FeeChargeRepository feeChargeRepository;
    private final PaymentRepository paymentRepository;

    public PaymentService(StudentRepository studentRepository, EnrolmentRepository enrolmentRepository, FeeChargeRepository feeChargeRepository, PaymentRepository paymentRepository){
        this.enrolmentRepository=enrolmentRepository;
        this.studentRepository=studentRepository;
        this.feeChargeRepository=feeChargeRepository;
        this.paymentRepository=paymentRepository;
    }

    public BigDecimal calculateOutstandingDues(Integer studentId){
        if(!studentRepository.existsById(studentId)){
            throw new StudentNotFoundException("Student not found");
        }
        List<Integer> enrolmentIds = enrolmentRepository.findByStudentId(studentId).stream().map(Enrolment::getId).toList();
        

        BigDecimal totalCharges = feeChargeRepository.findByEnrolmentIdIn(enrolmentIds).stream().map(FeeCharge::getAmount).reduce(BigDecimal.ZERO,BigDecimal:: add);
        
        BigDecimal totalPayments = paymentRepository.findByStudentId(studentId).stream().map(Payment::getAmount).reduce(BigDecimal.ZERO, BigDecimal:: add);

        return totalCharges.subtract(totalPayments);
    }
    
}
