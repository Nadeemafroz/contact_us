<%@page import="com.contact.model.RequestModel,java.util.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Request List</title>

<style>
.section{
    border:1px solid black;
    padding:10px;
    margin:10px;
}
</style>

</head>
<body>

<%
if(session.getAttribute("data") == null){
    response.sendRedirect("Login.jsp");
    return;
}

List<RequestModel> models =
    (List<RequestModel>)session.getAttribute("data");
%>

<h2>Active Requests</h2>

<div class="section">

<%
for(RequestModel x : models){

    if("active".equalsIgnoreCase(x.getStatus())){
%>

    <b>Name:</b> <%= x.getName() %> <br>

    <b>Email:</b> <%= x.getEmail() %> <br>

    <b>Message:</b> <%= x.getMessage() %> <br>

    <b>Status:</b> <%= x.getStatus() %> <br>

    <a href="StatusHandlerServlet?email=<%= x.getEmail() %>">
        Archive
    </a>

    <hr>

<%
    }
}
%>

</div>



<h2>Archived Requests</h2>

<div class="section">

<%
for(RequestModel x : models){

    if("archived".equalsIgnoreCase(x.getStatus())){
%>

    <b>Name:</b> <%= x.getName() %> <br>

    <b>Email:</b> <%= x.getEmail() %> <br>

    <b>Message:</b> <%= x.getMessage() %> <br>

    <b>Status:</b> <%= x.getStatus() %> <br>

    <hr>

<%
    }
}
%>

</div>

</body>
</html>