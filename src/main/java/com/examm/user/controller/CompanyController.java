package com.examm.user.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examm.user.model.Company;
import com.examm.user.model.Employee;
import com.examm.user.service.CompanyService;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping
    public ResponseEntity<Company> addCompany(@RequestBody Company company) {
        return new ResponseEntity<>(companyService.addCompany(company), HttpStatus.CREATED);
    }

    @PostMapping("/{companyId}/employees")
    public ResponseEntity<Employee> addEmployeeToCompany(@PathVariable Long companyId, @RequestBody Employee employee) {
        return new ResponseEntity<>(companyService.addEmployeeToCompany(companyId, employee), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
    }

    @GetMapping("/name/{companyName}")
    public ResponseEntity<Company> getCompanyByName(@PathVariable String companyName) {
        return new ResponseEntity<>(companyService.getCompanyByName(companyName), HttpStatus.OK);
    }

    @PutMapping("/{companyId}")
    public ResponseEntity<Company> updateCompany(@PathVariable Long companyId, @RequestBody Company company) {
        return new ResponseEntity<>(companyService.updateCompany(companyId, company), HttpStatus.OK);
    }

    @DeleteMapping("/name/{companyName}")
    public ResponseEntity<String> deleteCompanyByName(@PathVariable String companyName) {
        companyService.deleteCompanyByName(companyName);
        return new ResponseEntity<>("Company and its employees deleted successfully.", HttpStatus.OK);
    }
}


