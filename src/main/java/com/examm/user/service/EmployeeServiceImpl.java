package com.examm.user.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examm.user.exception.ResourceNotFoundException;
import com.examm.user.model.Employee;
import com.examm.user.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    public Employee updateEmployee(Long employeeId, Employee updatedEmployee) {
        Employee existing = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID " + employeeId));

        existing.setName(updatedEmployee.getName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setPosition(updatedEmployee.getPosition());

        return employeeRepo.save(existing);
    }

	@Override
	public Object addEmployeeToCompany(Long companyId, Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}
}

