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
 * Servlet implementation class StatusHandlerServlet
 */
@WebServlet("/StatusHandlerServlet")
public class StatusHandlerServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		AdminDao dao = new AdminDao();
		
		try {
			dao.setStatus(request.getParameter("email"));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		List<RequestModel> data = null;
		
		try {
			data = dao.getAllRequests();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		HttpSession session = request.getSession();
		session.setAttribute("data", data);
		response.sendRedirect("RequestList.jsp");
	
	}
	

}
