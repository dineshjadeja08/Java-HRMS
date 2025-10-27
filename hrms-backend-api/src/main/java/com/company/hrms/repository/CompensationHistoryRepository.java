package com.company.hrms.repository;

import com.company.hrms.model.CompensationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompensationHistoryRepository extends JpaRepository<CompensationHistory, Long> {
    
    List<CompensationHistory> findByEmployeeId(Long employeeId);
    
    List<CompensationHistory> findByEmployeeIdOrderByEffectiveDateDesc(Long employeeId);
}
