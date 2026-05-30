package com.contact.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
	private static final String URL = "jdbc:postgresql://localhost:5432/contact_db";
	private static final String USER = "postgres";
	private static final String PASSWORD = "123456";
	
	public static Connection getConnection() {
		
		
		Connection con = null;
		
		try {
			
			Class.forName("org.postgresql.Driver");
			
			con = DriverManager.getConnection(URL, USER, PASSWORD);
			
			
		}catch(Exception e) {
			System.out.println("some error in creating database connection ");
		}
		
		
		return con;
		
	}
}
