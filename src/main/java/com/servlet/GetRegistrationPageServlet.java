package com.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetRegistrationPageServlet extends HttpServlet {

	//It will handle GET and POST both requests..
	//Server will call this method
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	//  System.out.println("Register Servlet Service Method Called");
		
	//	resp.getWriter().print("Registration Page");  //Browser Response
		
		resp.sendRedirect("register-employee.jsp");
		
	}
	
}
