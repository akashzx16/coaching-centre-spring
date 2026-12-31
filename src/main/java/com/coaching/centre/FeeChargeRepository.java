package com.coaching.centre;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeChargeRepository extends JpaRepository<FeeCharge,Integer> {
    boolean existsByEnrolmentIdAndCycleStart(int enrolmentId, LocalDate cycleStart);

    List<FeeCharge> findByEnrolmentIdOrderByCycleStartAsc(int enrolmentId);
    List<FeeCharge> findByEnrolmentIdIn(List<Integer> enrolmentIds);
    
}
