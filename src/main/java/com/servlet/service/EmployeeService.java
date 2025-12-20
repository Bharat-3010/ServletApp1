package com.servlet.service;

import java.util.ArrayList;

import com.servlet.dao.EmployeeDao;
import com.servlet.entity.Employee;

public class EmployeeService {
	
	EmployeeDao dao=new EmployeeDao();
	
	public ArrayList<Employee> getAllEmp()
	{
		ArrayList<Employee> employees= dao.getAllEmployees();
		
		return employees;
	}
	
	
	
	public String registerEmp(Employee employee)
	{
		String msg=dao.registerEmployee(employee);
		
		return msg;
	}
	
	public Employee loginEmployee(String email,String password)
	{
		Employee loginEmployee = dao.loginEmployee(email, password);
		
		return loginEmployee;
	}

}
