package com.company.hrms.repository;

import com.company.hrms.model.PayrollRun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PayrollRunRepository extends JpaRepository<PayrollRun, Long> {
    
    List<PayrollRun> findByStatus(PayrollRun.PayrollStatus status);
    
    List<PayrollRun> findByPayPeriodStartAndPayPeriodEnd(LocalDate startDate, LocalDate endDate);
    
    List<PayrollRun> findByPayDateBetween(LocalDate startDate, LocalDate endDate);
}
