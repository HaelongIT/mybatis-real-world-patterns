package com.example.practice.service;

import com.example.practice.mapper.AdvancedMapper;
import com.example.practice.model.DepartmentSummary;
import com.example.practice.model.EmployeeDetail;
import com.example.practice.model.Project;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class AdvancedService {

    private final AdvancedMapper advancedMapper;

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getEmployeesWithDept(Long deptId) {
        return advancedMapper.selectEmployeeWithDept(deptId);
    }

    @Transactional(readOnly = true)
    public List<EmployeeDetail> getEmployeeDetails(Double minSalary) {
        return advancedMapper.selectEmployeeDetails(minSalary);
    }

    @Transactional(readOnly = true)
    public List<Project> searchProjects(Map<String, Object> params) {
        return advancedMapper.searchProjects(params);
    }

    /**
     * 프로젝트 삭제 (Ac152의 Stored Procedure 삭제 로직 흉내)
     * 실제로는 외래키 제약조건 등을 고려하여 자식 테이블부터 삭제해야 함.
     */
    public void deleteProject(Long projId) {
        // 실제로는 여기서 project_assignment 삭제 등을 먼저 호출하거나
        // cascade 설정이 되어 있어야 함.
        advancedMapper.deleteProjectWithDependencies(projId);
    }

    @Transactional(readOnly = true)
    public List<DepartmentSummary> getDeptSummary() {
        return advancedMapper.selectDeptSummary();
    }
}
