package com.karthick.employeemgmt.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AppDTOs {

    // ===== DEPARTMENT =====
    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DepartmentRequest {
        @NotBlank(message = "Department name is required")
        private String name;
        private String description;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class DepartmentResponse {
        private Long id;
        private String name;
        private String description;
        private int totalEmployees;
        private BigDecimal totalSalary;
        private BigDecimal averageSalary;
    }

    // ===== EMPLOYEE =====
    @Data @NoArgsConstructor @AllArgsConstructor
    public static class EmployeeRequest {
        @NotBlank(message = "First name is required")
        private String firstName;

        @NotBlank(message = "Last name is required")
        private String lastName;

        @Email(message = "Valid email is required")
        @NotBlank(message = "Email is required")
        private String email;

        @NotBlank(message = "Phone is required")
        private String phone;

        @NotBlank(message = "Designation is required")
        private String designation;

        @NotNull(message = "Salary is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
        private BigDecimal salary;

        @NotNull(message = "Joining date is required")
        private LocalDate joiningDate;

        @NotNull(message = "Department ID is required")
        private Long departmentId;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class EmployeeUpdateRequest {
        private String firstName;
        private String lastName;
        private String phone;
        private String designation;
        private BigDecimal salary;
        private LocalDate joiningDate;
        private Long departmentId;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class EmployeeResponse {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String designation;
        private BigDecimal salary;
        private LocalDate joiningDate;
        private String departmentName;
        private LocalDateTime createdAt;
    }

    // ===== SALARY SUMMARY =====
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class SalarySummary {
        private String departmentName;
        private int totalEmployees;
        private BigDecimal totalSalary;
        private BigDecimal averageSalary;
        private BigDecimal minSalary;
        private BigDecimal maxSalary;
    }

    // ===== API RESPONSE =====
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class ApiResponse<T> {
        private boolean success;
        private String message;
        private T data;

        public static <T> ApiResponse<T> success(String message, T data) {
            return ApiResponse.<T>builder().success(true).message(message).data(data).build();
        }

        public static <T> ApiResponse<T> error(String message) {
            return ApiResponse.<T>builder().success(false).message(message).build();
        }
    }
}
