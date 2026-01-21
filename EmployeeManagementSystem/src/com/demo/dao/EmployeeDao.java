package com.demo.dao;

import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Employee;

public class EmployeeDao {
	
	private List<Employee> elist= new ArrayList<>();

	public void addEmpl(Employee emp) {
		elist.add(emp);
	}

	public Employee getEmplById(int id) {
		for(Employee emp : elist) {
			if(emp.getId() == id) {
				return emp;
			}
		}
		
		
		return null;
	}

	public List<Employee> getAll() {
		return elist;
	}

	public boolean delEmplById(int id) {
		Employee emp = getEmplById(id);
		if(emp != null) {
			elist.remove(emp);
			return true;
		}
		return false;
	}

}
