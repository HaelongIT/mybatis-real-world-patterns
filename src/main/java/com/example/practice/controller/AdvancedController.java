package com.example.practice.controller;

import com.example.practice.model.DepartmentSummary;
import com.example.practice.model.EmployeeDetail;
import com.example.practice.model.Project;
import com.example.practice.service.AdvancedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/advanced")
@RequiredArgsConstructor
public class AdvancedController {

    private final AdvancedService service;

    // Mg1515: Implicit Join
    @GetMapping("/employees/implicit-join")
    public ResponseEntity<List<Map<String, Object>>> getEmployeesImplicit(@RequestParam(required = false) Long deptId) {
        return ResponseEntity.ok(service.getEmployeesWithDept(deptId));
    }

    // Ac1572: Left Join & ResultMap
    @GetMapping("/employees/details")
    public ResponseEntity<List<EmployeeDetail>> getEmployeeDetails(@RequestParam(required = false) Double minSalary) {
        return ResponseEntity.ok(service.getEmployeeDetails(minSalary));
    }

    // Ac152: Dynamic Search
    @GetMapping("/projects/search")
    public ResponseEntity<List<Project>> searchProjects(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(service.searchProjects(params));
    }

    // Ac152: Delete (Simulation)
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
        return ResponseEntity.ok().build();
    }

    // Mg1412: Statistics & Aggregation
    @GetMapping("/departments/summary")
    public ResponseEntity<List<DepartmentSummary>> getDeptSummary() {
        return ResponseEntity.ok(service.getDeptSummary());
    }
}
