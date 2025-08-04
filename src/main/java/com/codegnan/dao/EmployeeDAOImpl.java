package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.Employee;
import com.codegnan.factories.ConnectionFactory;

public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public String save(Employee employee) {
		String status = "failure";
		String sql = "insert into emp1 values(?,?,?,?)";
		try {
			if (findById(employee.getEno()) == null) {
				try (Connection con = ConnectionFactory.getConnection();
						PreparedStatement pst = con.prepareStatement(sql)) {
					pst.setInt(1, employee.getEno());
					pst.setString(2, employee.getEname());
					pst.setFloat(3, employee.getEsal());
					pst.setString(4, employee.getEaddr());
					if (pst.executeUpdate() == 1) {
						status = "success";
					}
				}
			} else {
				status = "existed";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public Employee findById(int eno) {
		Employee employee = null;
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pst = con.prepareStatement("select*from emp1 where eno=?")) {
			pst.setInt(1, eno);
			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					employee = new Employee();
					employee.setEno(rs.getInt("eno"));
					employee.setEname(rs.getString("ename"));
					employee.setEsal(rs.getFloat("esal"));
					employee.setEaddr(rs.getString("eaddr"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}

	@Override
	public List<Employee> findAll() {
		List<Employee> employee = new ArrayList<>();
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pst = con.prepareStatement("select*from emp1");
				ResultSet rs = pst.executeQuery()) {
			while (rs.next()) {
				Employee emp = new Employee();
				emp.setEno(rs.getInt("eno"));
				emp.setEname(rs.getString("ename"));
				emp.setEsal(rs.getFloat("esal"));
				emp.setEaddr(rs.getString("eaddr"));
				employee.add(emp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return employee;
	}

	@Override
	public String update(Employee employee) {
		String status = "failure";
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pst = con
						.prepareStatement("update emp1 set ename=?,esal=?," + "eaddr=? where eno=?")) {
			pst.setString(1, employee.getEname());
			pst.setFloat(2, employee.getEsal());
			pst.setString(3, employee.getEaddr());
			pst.setInt(4, employee.getEno());
			if (pst.executeUpdate() == 1) {
				status = "success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public String deleteById(int eno) {
		String status = "failure";
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pst = con.prepareStatement("delete from emp1 where eno=?")) {
			pst.setInt(1, eno);
			if (pst.executeUpdate() == 1) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

}
