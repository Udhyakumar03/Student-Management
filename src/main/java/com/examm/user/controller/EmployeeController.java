package com.examm.user.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examm.user.model.Employee;
import com.examm.user.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/{companyId}")
    public ResponseEntity<Object> addEmployee(@PathVariable Long companyId, @RequestBody Employee employee) {
        return ResponseEntity.status(201).body(employeeService.addEmployeeToCompany(companyId, employee));
    }

    @GetMapping
    public ResponseEntity<Object> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
}
