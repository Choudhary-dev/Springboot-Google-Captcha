package com.chandan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chandan.model.Employee;
import com.chandan.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
	
	@Autowired
	private EmployeeRepo employeeRepo;

	@Override
	public Integer createEmployee(Employee e) {
		
		Employee savedEmp = employeeRepo.save(e);
		// TODO Auto-generated method stub
		return savedEmp.getId();
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeRepo.findAll();
	}

}
