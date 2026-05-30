<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome Page</title>

<style>
body{
    font-family: Arial;
    background-color: lightgray;
}

.container{
    background-color: white;
    width: 400px;
    margin: 100px auto;
    padding: 20px;
    text-align: center;
    border: 1px solid black;
}

a{
    text-decoration: none;
}

.button{
    background-color: blue;
    color: white;
    padding: 10px;
    margin: 10px;
    display: block;
}
</style>

</head>
<body>

<div class="container">

    <h1>Welcome</h1>

    <p>Contact Us Page</p>

    <a href="Login.jsp" class="button">
        Admin Login
    </a>

    <a href="ContactUs.jsp" class="button">
        Contact Us
    </a>

</div>

</body>
</html>