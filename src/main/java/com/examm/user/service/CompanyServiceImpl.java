package com.examm.user.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examm.user.exception.ResourceNotFoundException;
import com.examm.user.model.Company;
import com.examm.user.model.Employee;
import com.examm.user.repository.CompanyRepository;
import com.examm.user.repository.EmployeeRepository;

import java.util.*;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyRepository companyRepo;

    @Autowired
    private EmployeeRepository employeeRepo;

    public Company addCompany(Company company) {
        for (Employee emp : company.getEmployees()) {
            emp.setCompany(company);
        }
        return companyRepo.save(company);
    }

    public Employee addEmployeeToCompany(Long companyId, Employee employee) {
        Company company = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID " + companyId));
        employee.setCompany(company);
        return employeeRepo.save(employee);
    }

    public List<Company> getAllCompanies() {
        return companyRepo.findAll();
    }

    public Company getCompanyByName(String name) {
        return companyRepo.findByCompanyName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with name " + name));
    }

    public Company updateCompany(Long companyId, Company updatedCompany) {
        Company existing = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID " + companyId));

        existing.setCompanyId(updatedCompany.getCompanyId());
        existing.setLocation(updatedCompany.getLocation());
        return companyRepo.save(existing);
    }

    public void deleteCompanyByName(String name) {
        Company company = companyRepo.findByCompanyName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with name " + name));
        companyRepo.delete(company);
    }
}


