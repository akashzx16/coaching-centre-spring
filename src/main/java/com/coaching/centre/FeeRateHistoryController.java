package com.coaching.centre;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/fee-rates")
public class FeeRateHistoryController {
    private final FeeRateHistoryRepository feeRateHistoryRepository;
    private final BatchRepository batchRepository;

    public FeeRateHistoryController(FeeRateHistoryRepository feeRateHistoryRepository, BatchRepository batchRepository){
        this.feeRateHistoryRepository=feeRateHistoryRepository;
        this.batchRepository=batchRepository;

    }
    @PostMapping 
    public ResponseEntity <FeeRateHistory> createFeeRate (@Valid @RequestBody FeeRateHistory feeRateHistory){
        if(feeRateHistoryRepository.existsById(feeRateHistory.getId())){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        
        if(!batchRepository.existsById(feeRateHistory.getBatchId())){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        if(feeRateHistoryRepository.existsByBatchIdAndEffectiveFrom(feeRateHistory.getBatchId(), feeRateHistory.getEffectiveFrom())){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        FeeRateHistory saved = feeRateHistoryRepository.save(feeRateHistory);       
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping 
    public ResponseEntity<List<FeeRateHistory>> getAllFeeRate(){
        List<FeeRateHistory> feeRates = feeRateHistoryRepository.findAll();
        return ResponseEntity.ok(feeRates);
    }
    @GetMapping ("/applicable")
    public ResponseEntity <FeeRateHistory>  getApplicableFeeRate(@RequestParam int batchId,@RequestParam LocalDate cycleStart){
        if(!batchRepository.existsById(batchId)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return feeRateHistoryRepository.findFirstByBatchIdAndEffectiveFromLessThanEqualOrderByEffectiveFromDesc(batchId,cycleStart)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
