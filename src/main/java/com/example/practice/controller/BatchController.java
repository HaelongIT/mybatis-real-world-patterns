package com.example.practice.controller;

import com.example.practice.model.Employee;
import com.example.practice.service.BatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchController {

    private final BatchService batchService;

    // Bulk Insert
    @PostMapping("/employees")
    public ResponseEntity<String> createEmployees(@RequestBody List<Employee> employees) {
        batchService.registerEmployees(employees);
        return ResponseEntity.ok("Successfully registered " + employees.size() + " employees.");
    }

    // Bulk Delete
    // Usage: /api/batch/employees?ids=1,2,3
    @DeleteMapping("/employees")
    public ResponseEntity<String> deleteEmployees(@RequestParam List<Long> ids) {
        batchService.removeEmployees(ids);
        return ResponseEntity.ok("Successfully deleted " + ids.size() + " employees.");
    }

    // Bulk Select
    // Usage: /api/batch/employees?ids=1,2,3
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getEmployees(@RequestParam List<Long> ids) {
        return ResponseEntity.ok(batchService.getEmployeesByIds(ids));
    }
}
