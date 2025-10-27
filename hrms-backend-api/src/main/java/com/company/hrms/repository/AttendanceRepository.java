package com.company.hrms.repository;

import com.company.hrms.model.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    
    List<Attendance> findByEmployeeId(Long employeeId);
    
    List<Attendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate startDate, LocalDate endDate);
    
    Optional<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
    
    Page<Attendance> findByIsReviewed(Boolean isReviewed, Pageable pageable);
    
    @Query("SELECT a FROM Attendance a WHERE a.employee.manager.id = :managerId AND a.isReviewed = false")
    List<Attendance> findUnreviewedRecordsByManager(@Param("managerId") Long managerId);
}
