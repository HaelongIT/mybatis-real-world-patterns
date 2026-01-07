package com.example.practice.mapper;

import com.example.practice.model.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BatchMapper {

    // 1. Bulk Insert (표준 Multi-row Insert 방식)
    // INSERT INTO employee (...) VALUES (...), (...), (...)
    void insertEmployeesBatch(@Param("employeeList") List<Employee> employeeList);

    // 2. Bulk Delete (IN 절 사용)
    // DELETE FROM employee WHERE id IN (1, 2, 3...)
    void deleteEmployeesBatch(@Param("ids") List<Long> ids);

    // 3. Bulk Select (IN 절 사용)
    // SELECT * FROM employee WHERE id IN (1, 2, 3...)
    List<Employee> selectEmployeesByIds(@Param("ids") List<Long> ids);
}
