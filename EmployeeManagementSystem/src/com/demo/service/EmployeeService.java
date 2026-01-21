package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;

public class EmployeeService {
	
	private EmployeeDao dao = new EmployeeDao();
	
	public void addEmployee(Employee emp) {
		dao.addEmpl(emp);
	}
	
	public Employee fetchEmployee(int id) {
		return dao.getEmplById(id);
	}

	public List<Employee> fetchAllEmployee() {
		return dao.getAll();
	}
	
	
	public String removeEmpl(int id) {
		boolean rem= dao.delEmplById(id);
		return rem ? "deleted" : "Not found";

	}

}
