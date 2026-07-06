<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Just Eat | Sign Up</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{

    min-height:100vh;

    display:flex;

    justify-content:center;

    align-items:center;

    background:linear-gradient(135deg,#eaf4ff,#dbeafe,#f5f9ff);

    padding:40px;

}

/* Main Container */

.signup-container{

    width:1000px;

    background:white;

    border-radius:25px;

    overflow:hidden;

    display:flex;

    box-shadow:0 15px 35px rgba(0,0,0,.15);

}

/* Left Side */

.left{

    width:45%;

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

/* Right Side */

.right{

    width:55%;

    padding:40px;

}

.right h2{

    text-align:center;

    color:#2563eb;

    margin-bottom:25px;

    font-size:34px;

}

/* Form */

.input-box{

    margin-bottom:18px;

}

.input-box label{

    display:block;

    margin-bottom:8px;

    color:#444;

    font-weight:bold;

}

.input-box input,
.input-box textarea{

    width:100%;

    padding:13px;

    border:1px solid #cbd5e1;

    border-radius:10px;

    font-size:16px;

    outline:none;

    transition:.3s;

}

.input-box input:focus,
.input-box textarea:focus{

    border-color:#2563eb;

    box-shadow:0 0 8px rgba(37,99,235,.3);

}

textarea{

    resize:none;

    height:80px;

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

/* Login Link */

.login{

    text-align:center;

    margin-top:20px;

}

.login a{

    color:#2563eb;

    text-decoration:none;

    font-weight:bold;

}

.login a:hover{

    text-decoration:underline;

}

/* Message */

.message{

    text-align:center;

    color:red;

    margin-bottom:15px;

    font-weight:bold;

}

/* Responsive */

@media(max-width:900px){

.signup-container{

flex-direction:column;

width:95%;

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

<div class="signup-container">

<div class="left">

<h1>🍔 Just Eat</h1>

<p>

Join Just Eat today and enjoy delicious meals delivered to your doorstep.

<br><br>

✔ Fast Delivery

<br>

✔ Fresh Food

<br>

✔ Easy Ordering

</p>

</div>

<div class="right">

<h2>Create Account</h2>

<%

String error=(String)request.getAttribute("error");

if(error!=null){

%>

<div class="message">

<%=error%>

</div>

<%

}

%>

<form action="signup" method="post">

<div class="input-box">

<label>Full Name</label>

<input
type="text"
name="fullName"
placeholder="Enter your full name"
required>

</div>

<div class="input-box">

<label>Email</label>

<input
type="email"
name="email"
placeholder="Enter your email"
required>

</div>

<div class="input-box">

<label>Phone Number</label>

<input
type="text"
name="phone"
placeholder="Enter phone number"
required>

</div>

<div class="input-box">

<label>Password</label>

<input
type="password"
name="password"
placeholder="Create password"
required>

</div>

<div class="input-box">

<label>Address</label>

<textarea
name="address"
placeholder="Enter delivery address"
required></textarea>

</div>

<button type="submit">

Create Account

</button>

</form>

<div class="login">

Already have an account?

<a href="login.jsp">

Login Here

</a>

</div>

</div>

</div>

</body>
</html>