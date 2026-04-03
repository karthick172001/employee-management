package com.karthick.employeemgmt.service;

import com.karthick.employeemgmt.dto.AppDTOs.*;
import com.karthick.employeemgmt.entity.Department;
import com.karthick.employeemgmt.exception.BadRequestException;
import com.karthick.employeemgmt.exception.ResourceNotFoundException;
import com.karthick.employeemgmt.repository.DepartmentRepository;
import com.karthick.employeemgmt.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentResponse createDepartment(DepartmentRequest request) {
        if (departmentRepository.existsByName(request.getName())) {
            throw new BadRequestException("Department already exists: " + request.getName());
        }
        Department dept = Department.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        return mapToResponse(departmentRepository.save(dept));
    }

    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public DepartmentResponse getDepartmentById(Long id) {
        return mapToResponse(findById(id));
    }

    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        Department dept = findById(id);
        dept.setName(request.getName());
        dept.setDescription(request.getDescription());
        return mapToResponse(departmentRepository.save(dept));
    }

    public void deleteDepartment(Long id) {
        Department dept = findById(id);
        if (!dept.getEmployees().isEmpty()) {
            throw new BadRequestException("Cannot delete department with existing employees");
        }
        departmentRepository.delete(dept);
    }

    private Department findById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    private DepartmentResponse mapToResponse(Department dept) {
        BigDecimal totalSalary = employeeRepository.findTotalSalaryByDepartment(dept.getId());
        BigDecimal avgSalary = employeeRepository.findAverageSalaryByDepartment(dept.getId());
        return DepartmentResponse.builder()
                .id(dept.getId())
                .name(dept.getName())
                .description(dept.getDescription())
                .totalEmployees(dept.getEmployees().size())
                .totalSalary(totalSalary != null ? totalSalary : BigDecimal.ZERO)
                .averageSalary(avgSalary != null ? avgSalary : BigDecimal.ZERO)
                .build();
    }
}
