<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action = "ContactServlet" method = "POST">
	
	
		Full Name : <br>
		<input type = "text" name = "name"> <br>
		E-mail : <br>
		<input type = "text" name = "email"> <br>
		Message <br>
		<textarea rows="10" cols="20" name = message></textarea> <br>
	
		<input type = "submit">
	
	
	
	
	
	</form>
</body>
</html>