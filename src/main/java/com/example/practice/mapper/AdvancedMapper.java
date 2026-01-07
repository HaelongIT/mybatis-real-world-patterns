package com.example.practice.mapper;

import com.example.practice.model.DepartmentSummary;
import com.example.practice.model.EmployeeDetail;
import com.example.practice.model.Project;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface AdvancedMapper {

    // Mg1515 Style: Implicit Join using WHERE clause
    List<Map<String, Object>> selectEmployeeWithDept(@Param("deptId") Long deptId);

    // Ac1572 Style: Explicit LEFT JOIN
    List<EmployeeDetail> selectEmployeeDetails(@Param("minSalary") Double minSalary);

    // Ac152 Style: Complex Dynamic SQL
    List<Project> searchProjects(Map<String, Object> params);

    // Ac152 Style: Simulated Stored Procedure (Multi-statement delete)
    // Note: H2 allows multiple statements if enabled, but here we will simulate the
    // logic
    void deleteProjectWithDependencies(@Param("projId") Long projId);

    // Mg1412 Style: Aggregation
    List<DepartmentSummary> selectDeptSummary();
}
