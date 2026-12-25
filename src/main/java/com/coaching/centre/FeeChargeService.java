package com.coaching.centre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service 
public class FeeChargeService {
    private final FeeChargeRepository feeChargeRepository;
    private final EnrolmentRepository enrolmentRepository;
    private final FeeRateHistoryRepository feeRateHistoryRepository;

    public FeeChargeService(FeeChargeRepository feeChargeRepository, EnrolmentRepository enrolmentRepository, FeeRateHistoryRepository feeRateHistoryRepository){
        this.feeChargeRepository=feeChargeRepository;
        this.enrolmentRepository=enrolmentRepository;
        this.feeRateHistoryRepository=feeRateHistoryRepository;
    }
    @Transactional 
    public List<FeeCharge> generateFeeCharges(int enrolmentId){
        Enrolment enrolment = enrolmentRepository.findById(enrolmentId)
                .orElseThrow(()-> new EnrolmentNotFoundException("Enrolment not found"));
        LocalDate joiningDate = enrolment.getJoiningDate();
        LocalDate leavingDate = enrolment.getLeavingDate();
        int batchId = enrolment.getBatchId();
        LocalDate today = LocalDate.now();
        LocalDate cuttoffDate;
        List <FeeCharge> generatedCharges = new ArrayList<>();
        int monthIndex =0;
        
        if (leavingDate == null){
            cuttoffDate=today;
        }
        else {
            cuttoffDate= leavingDate;
        }
        while(true){
            LocalDate cycleStart = joiningDate.plusMonths(monthIndex);
            LocalDate cycleEnd = joiningDate.plusMonths(monthIndex+1);
            if(cycleEnd.isAfter(cuttoffDate)){
                break;
            }
            if(feeChargeRepository.existsByEnrolmentIdAndCycleStart(enrolmentId, cycleStart)){
                monthIndex++;
                continue;
            }
            FeeRateHistory feeRate= feeRateHistoryRepository.findFirstByBatchIdAndEffectiveFromLessThanEqualOrderByEffectiveFromDesc(batchId, cycleStart)
        .orElseThrow(()-> new FeeRateNotFoundException("Applicable fee rate not found"));
               
            

                FeeCharge feeCharge = new FeeCharge(enrolmentId,cycleStart,cycleEnd,feeRate.getMonthlyFee());
                FeeCharge savedCharge = feeChargeRepository.save(feeCharge);
                generatedCharges.add(savedCharge);
                monthIndex++;
        }

        
             return generatedCharges;
    }

}
