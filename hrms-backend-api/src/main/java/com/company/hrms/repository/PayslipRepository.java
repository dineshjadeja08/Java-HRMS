package com.company.hrms.repository;

import com.company.hrms.model.Payslip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PayslipRepository extends JpaRepository<Payslip, Long> {
    
    List<Payslip> findByEmployeeId(Long employeeId);
    
    List<Payslip> findByPayrollRunId(Long payrollRunId);
    
    Optional<Payslip> findByEmployeeIdAndPayrollRunId(Long employeeId, Long payrollRunId);
}
