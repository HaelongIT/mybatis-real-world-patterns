package com.example.practice.model;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Project {
    private Long id;
    private String projName;
    private String status;
    private BigDecimal budget;
}
