package com.example.practice.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Employee {
    private Long id;
    private String name;
    private Long departmentId; // Changed from String department to ID for lookup/join
    private String role;
    private BigDecimal salary;
    private LocalDate hireDate;
}
