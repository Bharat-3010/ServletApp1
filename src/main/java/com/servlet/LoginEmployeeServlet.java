package com.servlet;

import java.io.IOException;

import com.servlet.entity.Employee;
import com.servlet.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginEmployeeServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		EmployeeService service= new EmployeeService();
		Employee emp= service.loginEmployee(email, password);
		
		if(emp !=null)
		{
		//  req.setAttribute("msg", "Login Successfull");
			req.setAttribute("email", emp.getEmail());
			
			req.getRequestDispatcher("profile.jsp").forward(req, resp);
		}else
		{
			req.setAttribute("msg", "Invalid Email or Password");
			req.getRequestDispatcher("login-employee.jsp").include(req, resp);
		}
		
	}
}
