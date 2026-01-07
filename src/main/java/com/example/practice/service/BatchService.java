package com.example.practice.service;

import com.example.practice.mapper.BatchMapper;
import com.example.practice.model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BatchService {

    private final BatchMapper batchMapper;

    public void registerEmployees(List<Employee> employees) {
        if (employees != null && !employees.isEmpty()) {
            batchMapper.insertEmployeesBatch(employees);
        }
    }

    public void removeEmployees(List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            batchMapper.deleteEmployeesBatch(ids);
        }
    }

    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return batchMapper.selectEmployeesByIds(ids);
    }
}
