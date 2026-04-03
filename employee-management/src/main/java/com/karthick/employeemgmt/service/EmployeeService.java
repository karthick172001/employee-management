package com.karthick.employeemgmt.service;

import com.karthick.employeemgmt.dto.AppDTOs.*;
import com.karthick.employeemgmt.entity.Department;
import com.karthick.employeemgmt.entity.Employee;
import com.karthick.employeemgmt.exception.BadRequestException;
import com.karthick.employeemgmt.exception.ResourceNotFoundException;
import com.karthick.employeemgmt.repository.DepartmentRepository;
import com.karthick.employeemgmt.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeResponse createEmployee(EmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists: " + request.getEmail());
        }
        Department dept = findDepartmentById(request.getDepartmentId());
        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .designation(request.getDesignation())
                .salary(request.getSalary())
                .joiningDate(request.getJoiningDate())
                .department(dept)
                .build();
        return mapToResponse(employeeRepository.save(employee));
    }

    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EmployeeResponse getEmployeeById(Long id) {
        return mapToResponse(findById(id));
    }

    public List<EmployeeResponse> getEmployeesByDepartment(Long departmentId) {
        Department dept = findDepartmentById(departmentId);
        return employeeRepository.findByDepartment(dept).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponse> getEmployeesByDesignation(String designation) {
        return employeeRepository.findByDesignation(designation).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponse> getEmployeesBySalaryRange(BigDecimal min, BigDecimal max) {
        return employeeRepository.findBySalaryRange(min, max).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request) {
        Employee employee = findById(id);
        if (request.getFirstName() != null) employee.setFirstName(request.getFirstName());
        if (request.getLastName() != null) employee.setLastName(request.getLastName());
        if (request.getPhone() != null) employee.setPhone(request.getPhone());
        if (request.getDesignation() != null) employee.setDesignation(request.getDesignation());
        if (request.getSalary() != null) employee.setSalary(request.getSalary());
        if (request.getJoiningDate() != null) employee.setJoiningDate(request.getJoiningDate());
        if (request.getDepartmentId() != null) {
            employee.setDepartment(findDepartmentById(request.getDepartmentId()));
        }
        return mapToResponse(employeeRepository.save(employee));
    }

    public void deleteEmployee(Long id) {
        Employee employee = findById(id);
        employeeRepository.delete(employee);
    }

    public SalarySummary getSalarySummaryByDepartment(Long departmentId) {
        Department dept = findDepartmentById(departmentId);
        List<Employee> employees = employeeRepository.findByDepartment(dept);

        if (employees.isEmpty()) {
            return SalarySummary.builder()
                    .departmentName(dept.getName())
                    .totalEmployees(0)
                    .totalSalary(BigDecimal.ZERO)
                    .averageSalary(BigDecimal.ZERO)
                    .minSalary(BigDecimal.ZERO)
                    .maxSalary(BigDecimal.ZERO)
                    .build();
        }

        BigDecimal total = employees.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal avg = total.divide(BigDecimal.valueOf(employees.size()), 2, java.math.RoundingMode.HALF_UP);

        BigDecimal min = employees.stream()
                .map(Employee::getSalary)
                .min(Comparator.naturalOrder())
                .orElse(BigDecimal.ZERO);

        BigDecimal max = employees.stream()
                .map(Employee::getSalary)
                .max(Comparator.naturalOrder())
                .orElse(BigDecimal.ZERO);

        return SalarySummary.builder()
                .departmentName(dept.getName())
                .totalEmployees(employees.size())
                .totalSalary(total)
                .averageSalary(avg)
                .minSalary(min)
                .maxSalary(max)
                .build();
    }

    private Employee findById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private Department findDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    private EmployeeResponse mapToResponse(Employee emp) {
        return EmployeeResponse.builder()
                .id(emp.getId())
                .firstName(emp.getFirstName())
                .lastName(emp.getLastName())
                .email(emp.getEmail())
                .phone(emp.getPhone())
                .designation(emp.getDesignation())
                .salary(emp.getSalary())
                .joiningDate(emp.getJoiningDate())
                .departmentName(emp.getDepartment().getName())
                .createdAt(emp.getCreatedAt())
                .build();
    }
}
