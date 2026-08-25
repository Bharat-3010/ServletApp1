package com.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetLoginPageServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	//  System.out.println("Login Servlet service method called");
		
		resp.sendRedirect("login-employee.jsp");
		
	}
	
}



####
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
