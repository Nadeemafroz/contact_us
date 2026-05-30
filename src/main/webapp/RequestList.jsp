<%@page import="com.contact.model.RequestModel,java.util.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%   
		if(session.getAttribute("data") == null){
			response.sendRedirect("Login.jsp");
			return;
		}
	
	
	%>

	<%
		List<RequestModel> models = (List<RequestModel>)session.getAttribute("data");
	
		for(RequestModel x:models){
			out.print(x.getName() + " ");
			out.print(x.getMessage() + " ");
			out.print(x.getEmail() + "<br>");
			out.print(x.getStatus());
		}
	
	%>>
</body>
</html>