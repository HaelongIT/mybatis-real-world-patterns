package com.example.practice.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Ac1572 스타일의 Join 결과 DTO
 * Employee 테이블과 Department 테이블을 Join하여 평면적(Flat) 구조로 매핑
 */
@Data
public class EmployeeDetail {
    // Employee Fields
    private Long id;
    private String name;
    private String role;
    private BigDecimal salary;

    // Department Fields (Joined)
    private String deptName;
    private String location;
}
