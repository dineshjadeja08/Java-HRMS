package com.company.hrms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payslips")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payslip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payroll_run_id", nullable = false)
    private PayrollRun payrollRun;

    @Column(nullable = false)
    private BigDecimal basicSalary;

    private BigDecimal allowances;
    private BigDecimal deductions;
    private BigDecimal tax;
    private BigDecimal bonus;

    @Column(nullable = false)
    private BigDecimal grossPay;

    @Column(nullable = false)
    private BigDecimal netPay;

    private String filePath;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        calculatePay();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        calculatePay();
    }

    private void calculatePay() {
        if (basicSalary != null) {
            BigDecimal totalAllowances = allowances != null ? allowances : BigDecimal.ZERO;
            BigDecimal totalDeductions = deductions != null ? deductions : BigDecimal.ZERO;
            BigDecimal totalTax = tax != null ? tax : BigDecimal.ZERO;
            BigDecimal totalBonus = bonus != null ? bonus : BigDecimal.ZERO;

            grossPay = basicSalary.add(totalAllowances).add(totalBonus);
            netPay = grossPay.subtract(totalDeductions).subtract(totalTax);
        }
    }
}
