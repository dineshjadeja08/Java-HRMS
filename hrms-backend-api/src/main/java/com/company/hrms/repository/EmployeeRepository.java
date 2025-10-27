package com.company.hrms.repository;

import com.company.hrms.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    Optional<Employee> findByEmail(String email);
    
    Optional<Employee> findByEmployeeId(String employeeId);
    
    List<Employee> findByDepartmentId(Long departmentId);
    
    Page<Employee> findByDepartmentId(Long departmentId, Pageable pageable);
    
    Page<Employee> findByStatus(Employee.EmployeeStatus status, Pageable pageable);
    
    List<Employee> findByManagerId(Long managerId);
    
    @Query("SELECT e FROM Employee e WHERE e.manager.id = :managerId AND e.status = :status")
    List<Employee> findActiveEmployeesByManager(@Param("managerId") Long managerId, 
                                                  @Param("status") Employee.EmployeeStatus status);
    
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.status = 'ACTIVE'")
    Long countActiveEmployees();
    
    Boolean existsByEmail(String email);
    
    Boolean existsByEmployeeId(String employeeId);
}
