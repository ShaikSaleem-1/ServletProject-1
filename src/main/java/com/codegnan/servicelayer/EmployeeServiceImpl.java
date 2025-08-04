package com.codegnan.servicelayer;

import java.util.List;

import com.codegnan.dao.EmployeeDAO;
import com.codegnan.dao.EmployeeDAOImpl;
import com.codegnan.dto.Employee;

public class EmployeeServiceImpl implements EmployeeService {
	EmployeeDAO dao = new EmployeeDAOImpl();

	@Override
	public String addEmployee(Employee employee) {

		return dao.save(employee);
	}

	@Override
	public Employee getEmployeeById(int eno) {
		// TODO Auto-generated method stub
		return dao.findById(eno);
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public String updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return dao.update(employee);
	}

	@Override
	public String deleteEmployee(int eno) {
		// TODO Auto-generated method stub
		return dao.deleteById(eno);
	}

}
