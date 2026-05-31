package com.contact.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.contact.model.*;

public class AdminDao {
	public List<RequestModel> getAllRequests() throws SQLException{
		
		Connection con = DatabaseConnection.getConnection();
		List<RequestModel> list= new ArrayList<>();
		
		
		Statement statement = con.createStatement();
		String query = "select * from contact";
		ResultSet rs = statement.executeQuery(query);
		
		//rs.next();
		
		while(rs.next()) {
			String name = rs.getString(1);
			String email = rs.getString(2);
			String message = rs.getString(3);
			String status = rs.getString(4);
			RequestModel model = new RequestModel(name, email, message,status);
			
			
			
			
			list.add(model);
			
			
			
			
		}
		
		return list;
		
	}
	
	
	
	public void saveRequest(RequestModel model) throws SQLException {
		
		String name = model.getName();
		String email = model.getEmail();
		String message = model.getMessage();
		String status = model.getStatus();
		
		Connection con = DatabaseConnection.getConnection();
		String query = "insert into contact values(?,?,?,?)";
		
		PreparedStatement statement = con.prepareStatement(query);
		statement.setString(1, name);
		statement.setString(2, email);
		statement.setString(3, message);
		statement.setString(4, status);
		
		
		
		
		statement.execute();
	}
	
	
	public void setStatus(String email) throws SQLException {
		
		Connection con = DatabaseConnection.getConnection();
		
		
		String query = "update contact set status = 'archived' where email = ?";
		PreparedStatement statement = con.prepareStatement(query);
		
		statement.setString(1, email);
		
		statement.execute();
		
		
		
		
		
	}
}
