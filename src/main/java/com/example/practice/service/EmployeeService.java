package com.example.practice.service;

import com.example.practice.mapper.EmployeeMapper;
import com.example.practice.model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService {

    private final EmployeeMapper mapper;

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return mapper.selectAll();
    }

    @Transactional(readOnly = true)
    public List<Employee> searchEmployees(String department, String role) {
        return mapper.selectByCondition(department, role);
    }

    @Transactional(readOnly = true)
    public Employee getEmployee(Long id) {
        return mapper.selectById(id);
    }

    public void createEmployee(Employee employee) {
        mapper.insert(employee);
    }

    public void updateEmployee(Employee employee) {
        mapper.update(employee);
    }

    public void deleteEmployee(Long id) {
        mapper.delete(id);
    }
}
