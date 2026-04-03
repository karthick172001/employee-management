package com.karthick.employeemgmt.repository;

import com.karthick.employeemgmt.entity.Department;
import com.karthick.employeemgmt.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment(Department department);
    List<Employee> findByDepartmentId(Long departmentId);
    boolean existsByEmail(String email);

    @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN :min AND :max")
    List<Employee> findBySalaryRange(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.department.id = :deptId")
    BigDecimal findAverageSalaryByDepartment(@Param("deptId") Long deptId);

    @Query("SELECT SUM(e.salary) FROM Employee e WHERE e.department.id = :deptId")
    BigDecimal findTotalSalaryByDepartment(@Param("deptId") Long deptId);

    List<Employee> findByDesignation(String designation);
}
