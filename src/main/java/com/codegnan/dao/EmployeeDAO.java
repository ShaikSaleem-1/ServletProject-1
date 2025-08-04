package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.Employee;

public interface EmployeeDAO {
	public String save(Employee employee);

	public Employee findById(int eno);

	public List<Employee> findAll();

	public String update(Employee employee);

	String deleteById(int eno);
}
