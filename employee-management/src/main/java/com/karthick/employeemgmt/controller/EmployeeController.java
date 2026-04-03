package com.karthick.employeemgmt.controller;

import com.karthick.employeemgmt.dto.AppDTOs.*;
import com.karthick.employeemgmt.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> create(
            @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Employee created", employeeService.createEmployee(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Employees fetched", employeeService.getAllEmployees()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Employee fetched", employeeService.getEmployeeById(id)));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getByDepartment(
            @PathVariable Long departmentId) {
        return ResponseEntity.ok(ApiResponse.success("Employees fetched",
                employeeService.getEmployeesByDepartment(departmentId)));
    }

    @GetMapping("/designation/{designation}")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getByDesignation(
            @PathVariable String designation) {
        return ResponseEntity.ok(ApiResponse.success("Employees fetched",
                employeeService.getEmployeesByDesignation(designation)));
    }

    @GetMapping("/salary-range")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getBySalaryRange(
            @RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return ResponseEntity.ok(ApiResponse.success("Employees fetched",
                employeeService.getEmployeesBySalaryRange(min, max)));
    }

    @GetMapping("/department/{departmentId}/salary-summary")
    public ResponseEntity<ApiResponse<SalarySummary>> getSalarySummary(
            @PathVariable Long departmentId) {
        return ResponseEntity.ok(ApiResponse.success("Salary summary fetched",
                employeeService.getSalarySummaryByDepartment(departmentId)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> update(
            @PathVariable Long id, @RequestBody EmployeeUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Employee updated", employeeService.updateEmployee(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted", null));
    }
}
