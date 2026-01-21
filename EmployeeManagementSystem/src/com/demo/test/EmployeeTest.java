package com.demo.test;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;

public class EmployeeTest {

	public static void main(String[] args) {
		
		EmployeeService eservice = new EmployeeService();
		
		eservice.addEmployee(new Employee(101, "Tanishqa", 50000));
		eservice.addEmployee(new Employee(102, "Ishika", 90000));
		
		
		System.out.println("All empl");
		eservice.fetchAllEmployee().forEach(System.out::println);
		
		System.out.println(eservice.fetchEmployee(102));
		
		System.out.println(eservice.removeEmpl(101));
		
		

	}

}
