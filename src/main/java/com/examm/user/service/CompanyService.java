package com.examm.user.service;


import java.util.List;

import com.examm.user.model.Company;
import com.examm.user.model.Employee;

public interface CompanyService {
	Company addCompany(Company company);
    Employee addEmployeeToCompany(Long companyId, Employee employee);
    List<Company> getAllCompanies();
    Company getCompanyByName(String name);
    Company updateCompany(Long companyId, Company updatedCompany);
    void deleteCompanyByName(String name);;
}

