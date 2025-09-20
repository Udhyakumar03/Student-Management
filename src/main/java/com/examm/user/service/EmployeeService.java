package com.examm.user.service;


import com.examm.user.model.Employee;

public interface EmployeeService {
   
	Employee updateEmployee(Long employeeId, Employee updatedEmployee);

	Object addEmployeeToCompany(Long companyId, Employee employee);

	Object getAllEmployees();
}
