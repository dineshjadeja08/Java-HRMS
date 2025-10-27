package com.company.hrms.repository;

import com.company.hrms.model.CourseEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseEnrollmentRepository extends JpaRepository<CourseEnrollment, Long> {
    
    List<CourseEnrollment> findByEmployeeId(Long employeeId);
    
    List<CourseEnrollment> findByCourseId(Long courseId);
    
    List<CourseEnrollment> findByStatus(CourseEnrollment.EnrollmentStatus status);
}
