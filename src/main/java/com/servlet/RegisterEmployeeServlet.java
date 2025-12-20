package com.servlet;

import java.io.IOException;

import com.servlet.entity.Employee;
import com.servlet.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//Servlet====Controller
//Main====Frontend
public class RegisterEmployeeServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
//		System.out.println();
		
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String gender=req.getParameter("gender");
		String city=req.getParameter("city");
		
		Employee emolyee = new Employee(name, email, password, gender, city);
		
		EmployeeService service=new EmployeeService();
		
		String msg=service.registerEmp(emolyee);
		
		req.setAttribute("message", msg);
		req.getRequestDispatcher("register-employee.jsp").include(req, resp);
		
//		System.out.println(name);
//		System.out.println(email);
//		System.out.println(password);
//		System.out.println(gender);
//		System.out.println(city);
	}
	
}
