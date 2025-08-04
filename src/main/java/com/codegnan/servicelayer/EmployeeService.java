package com.codegnan.servicelayer;

import java.util.List;

import com.codegnan.dto.Employee;

public interface EmployeeService {
	public String addEmployee(Employee employee);

	public Employee getEmployeeById(int eno);

	public List<Employee> getAllEmployee();

	public String updateEmployee(Employee employee);

	public String deleteEmployee(int eno);
}
