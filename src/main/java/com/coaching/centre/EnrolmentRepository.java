package com.coaching.centre;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrolmentRepository extends JpaRepository<Enrolment,Integer> {
    boolean existsByStudentIdAndBatchIdAndLeavingDateIsNull(int studentId, int batchId);
    boolean existsByStudentIdAndBatchIdAndLeavingDateIsNullAndIdNot(int studentId, int batchId, int id);
    List<Enrolment> findByStudentId(int studentId);

}
