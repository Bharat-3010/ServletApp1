package com.servlet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.servlet.entity.Employee;
import com.servlet.util.JDBCConnection;

public class EmployeeDao {
	
	Connection con=JDBCConnection.getConnection();
	
	public ArrayList<Employee> getAllEmployees()
	{
		ArrayList<Employee> employees= new ArrayList<Employee>();
		try {
			PreparedStatement pst=  con.prepareStatement("select * from employees");
			
			ResultSet rs=pst.executeQuery();
			
			while(rs.next())
			{
				String name=rs.getString("name");
				String email=rs.getString("email");
				String password=rs.getString("password");
				String gender=rs.getString("gender");
				String city=rs.getString("city");
				
				Employee employee= new Employee(name, email, password, gender, city);
				
				employees.add(employee);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return employees;
	}
	
	
	
	public String registerEmployee(Employee employee)
	{
		try {
		PreparedStatement pst= con.prepareStatement("insert into employees values(?,?,?,?,?)");
		
		pst.setString(1, employee.getName());
		pst.setString(2, employee.getEmail());
		pst.setString(3, employee.getPassword());
		pst.setString(4, employee.getGender());
		pst.setString(5, employee.getCity());
		
		pst.execute();
		
		
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return "Employee Register Success";
	}
	
	public Employee loginEmployee(String email,String password){
		Employee employee =null;
		try {
			PreparedStatement pst= con.prepareStatement("select * from employees where email=? and password=?");
			
			pst.setString(1, email);
			pst.setString(2, password);
			
			pst.executeQuery();
			
			ResultSet rs =pst.executeQuery();
			
			while(rs.next())
			{
				String email1=rs.getString("email");
				String password1=rs.getString("password");
				
			    employee = new Employee(email1, password1);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return employee;
	}
	
	

}

