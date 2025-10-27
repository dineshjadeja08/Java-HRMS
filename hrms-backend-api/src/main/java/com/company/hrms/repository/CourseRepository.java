package com.company.hrms.repository;

import com.company.hrms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    List<Course> findByStatus(Course.CourseStatus status);
    
    List<Course> findByInstructor(String instructor);
}
