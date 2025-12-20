package com.servlet.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {

	private static final String url="jdbc:mysql://localhost:3306/jsp_servlet";
	
	private static final String username="root";
	private static final String password="root";
	
	public static Connection getConnection()
	{
		Connection connection =null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection=DriverManager.getConnection(url, username, password);
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return connection;
	}
	
}
