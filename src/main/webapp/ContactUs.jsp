<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Us</title>

<style>
body{
    background-color:#eeeeee;
    font-family:Arial;
}

.container{
    width:350px;
    margin:50px auto;
    background-color:white;
    border:1px solid lightgray;
}

.header{
    background-color:#dddddd;
    padding:15px;
}

.header h2{
    margin:0;
}

.header p{
    margin:5px 0 0 0;
    font-size:12px;
    color:gray;
}

.form-body{
    padding:20px;
}

input[type=text]{
    width:250px;
    padding:5px;
    margin-top:5px;
    margin-bottom:15px;
}

textarea{
    width:250px;
    margin-top:5px;
}

input[type=submit]{
    background-color:gray;
    color:white;
    border:none;
    padding:10px 20px;
    margin-top:15px;
}
</style>

</head>
<body>

<div class="container">

    <div class="header">
        <h2>Contact Us</h2>
        <p>Please fill this form in a decent manner</p>
    </div>

    <div class="form-body">

        <form action="ContactServlet" method="POST">

            Full Name <br>
            <input type="text" name="name"> <br>

            E-mail <br>
            <input type="text" name="email"> <br>

            Message <br>
            <textarea rows="6" cols="30" name="message"></textarea>
            <br>

            <input type="submit" value="SUBMIT">

        </form>

    </div>

</div>

</body>
</html>