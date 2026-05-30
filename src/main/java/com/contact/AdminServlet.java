package com.contact;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.contact.dao.AdminDao;
import com.contact.model.RequestModel;

/**
 * Servlet implementation class AdminServlet
 */
@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		AdminDao dao = new AdminDao();
		List<RequestModel> data = null;
		
		try {
			data = dao.getAllRequests();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		HttpSession session = request.getSession();
		
		session.setAttribute("data", data);
		
		response.sendRedirect("RequestList.jsp");
		
		
		
		
		
		
		
		
	}

	

}
