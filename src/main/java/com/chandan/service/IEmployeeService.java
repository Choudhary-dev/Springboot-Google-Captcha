package com.chandan.service;

import java.util.List;

import com.chandan.model.Employee;

public interface IEmployeeService {
	
	Integer createEmployee(Employee e);
	List<Employee> getAllEmployees();

}
