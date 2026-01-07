package com.example.practice.mapper;

import com.example.practice.model.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> selectAll();

    // Dynamic SQL example
    List<Employee> selectByCondition(@Param("department") String department, @Param("role") String role);

    Employee selectById(Long id);

    void insert(Employee employee);

    void update(Employee employee);

    void delete(Long id);
}
