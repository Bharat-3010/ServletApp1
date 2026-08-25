package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.servlet.entity.Employee;
import com.servlet.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetAllEmployees extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		EmployeeService service=new EmployeeService();
		
		ArrayList<Employee> employees = service.getAllEmp();
		
		if(employees.isEmpty())
		{
			req.setAttribute("msg", "Employees not found in Database");
			req.getRequestDispatcher("employees.jsp").forward(req, resp);
		}else
		{
			req.setAttribute("employees", employees);
			req.getRequestDispatcher("employees.jsp").forward(req, resp);
		}
	}
	
}

###TEST
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		EmployeeService service=new EmployeeService();
		
		ArrayList<Employee> employees = service.getAllEmp();
		
		if(employees.isEmpty())
		{
			req.setAttribute("msg", "Employees not found in Database");
			req.getRequestDispatcher("employees.jsp").forward(req, resp);
		}else
		{
			req.setAttribute("employees", employees);
			req.getRequestDispatcher("employees.jsp").forward(req, resp);
		}
	}
