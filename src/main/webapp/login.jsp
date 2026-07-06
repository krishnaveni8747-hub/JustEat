<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Just Eat | Login</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{

    height:100vh;

    display:flex;

    justify-content:center;

    align-items:center;

    background:linear-gradient(135deg,#eaf4ff,#dbeafe,#f5f9ff);

}

/* Login Container */

.login-container{

    width:900px;

    background:white;

    border-radius:25px;

    overflow:hidden;

    display:flex;

    box-shadow:0 15px 35px rgba(0,0,0,.15);

}

/* Left Section */

.left{

    width:50%;

    background:linear-gradient(135deg,#2563eb,#4f46e5);

    color:white;

    display:flex;

    flex-direction:column;

    justify-content:center;

    align-items:center;

    padding:40px;

}

.left h1{

    font-size:45px;

    margin-bottom:20px;

}

.left p{

    font-size:18px;

    text-align:center;

    line-height:30px;

}

/* Right Section */

.right{

    width:50%;

    padding:50px;

}

.right h2{

    text-align:center;

    color:#2563eb;

    margin-bottom:30px;

    font-size:34px;

}

.input-box{

    margin-bottom:20px;

}

.input-box label{

    display:block;

    margin-bottom:8px;

    color:#444;

    font-weight:bold;

}

.input-box input{

    width:100%;

    padding:14px;

    border:1px solid #cbd5e1;

    border-radius:10px;

    font-size:16px;

    outline:none;

    transition:.3s;

}

.input-box input:focus{

    border-color:#2563eb;

    box-shadow:0 0 8px rgba(37,99,235,.3);

}

/* Button */

button{

    width:100%;

    padding:15px;

    border:none;

    border-radius:12px;

    background:linear-gradient(135deg,#2563eb,#4f46e5);

    color:white;

    font-size:18px;

    cursor:pointer;

    transition:.3s;

}

button:hover{

    transform:translateY(-2px);

    box-shadow:0 8px 18px rgba(37,99,235,.35);

}

/* Register Link */

.register{

    text-align:center;

    margin-top:20px;

}

.register a{

    color:#2563eb;

    text-decoration:none;

    font-weight:bold;

}

.register a:hover{

    text-decoration:underline;

}

/* Error */

.error{

    color:red;

    text-align:center;

    margin-bottom:15px;

    font-weight:bold;

}

/* Footer */

.footer{

    text-align:center;

    margin-top:25px;

    color:#777;

    font-size:14px;

}

/* Responsive */

@media(max-width:850px){

.login-container{

width:95%;

flex-direction:column;

}

.left{

width:100%;

padding:30px;

}

.right{

width:100%;

}

}

</style>

</head>

<body>

<div class="login-container">

<div class="left">

<h1>🍔 Just Eat</h1>

<p>

Fresh Food <br>

Fast Delivery <br>

Delicious Moments

</p>

</div>

<div class="right">

<h2>Login</h2>

<%

String error=(String)request.getAttribute("error");

if(error!=null){

%>

<div class="error">

<%=error%>

</div>

<%

}

%>

<form action="login" method="post">

<div class="input-box">

<label>Email</label>

<input
type="email"
name="email"
placeholder="Enter your email"
required>

</div>

<div class="input-box">

<label>Password</label>

<input
type="password"
name="password"
placeholder="Enter your password"
required>

</div>

<button type="submit">

Login

</button>

</form>

<div class="register">

Don't have an account?

<a href="signup.jsp">

Create Account

</a>

</div>

<div class="footer">

© 2026 Just Eat • Online Food Delivery

</div>

</div>

</div>

</body>
</html>