package com.example.practice.model;

import lombok.Data;
import java.math.BigDecimal;

/**
 * Mg1412 스타일의 집계(Summary) 결과 DTO
 */
@Data
public class DepartmentSummary {
    private String deptName;
    private Long employeeCount;
    private BigDecimal totalSalary;
    private BigDecimal averageSalary;
    private String salaryGrade; // CASE WHEN (DECODE) 예제용
}
