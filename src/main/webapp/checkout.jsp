<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.justeat.model.Cart"%>

<%
Cart cart = (Cart)session.getAttribute("cart");

if(cart == null || cart.getItems().isEmpty()){
    response.sendRedirect("cart");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Checkout | Just Eat</title>

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>

/* ================= RESET ================= */
*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',sans-serif;
}

body{
background:linear-gradient(-45deg,#e0f2fe,#dbeafe,#fff7ed,#f5f3ff);
background-size:400% 400%;
animation:bgMove 12s ease infinite;
min-height:100vh;
}

@keyframes bgMove{
0%{background-position:0% 50%;}
50%{background-position:100% 50%;}
100%{background-position:0% 50%;}
}

/* ================= CONTAINER ================= */
.container{
width:420px;
margin:60px auto;
background:white;
padding:35px;
border-radius:18px;
box-shadow:0 15px 35px rgba(0,0,0,.15);
animation:fadeIn 0.8s ease;
}

@keyframes fadeIn{
from{opacity:0; transform:translateY(30px);}
to{opacity:1; transform:translateY(0);}
}

/* ================= TITLE ================= */
h1{
text-align:center;
margin-bottom:25px;
color:#2563eb;
font-size:32px;
}

/* ================= LABEL ================= */
label{
display:block;
margin-top:15px;
font-weight:600;
color:#333;
}

/* ================= INPUT ================= */
input, textarea{
width:100%;
padding:12px;
margin-top:8px;
border:1px solid #cbd5e1;
border-radius:10px;
outline:none;
transition:.3s;
}

input:focus, textarea:focus{
border-color:#2563eb;
box-shadow:0 0 8px rgba(37,99,235,.2);
}

/* ================= TOTAL ================= */
.total{
margin-top:25px;
font-size:22px;
font-weight:bold;
text-align:center;
color:#16a34a;
background:#ecfdf5;
padding:12px;
border-radius:10px;
border:1px solid #bbf7d0;
}

/* ================= BUTTON ================= */
button{
width:100%;
padding:14px;
margin-top:25px;
border:none;
background:linear-gradient(90deg,#2563eb,#38bdf8);
color:white;
font-size:18px;
border-radius:30px;
cursor:pointer;
transition:.3s;
font-weight:bold;
}

button:hover{
transform:scale(1.05);
box-shadow:0 10px 20px rgba(37,99,235,.3);
}

/* ================= SMALL SCREEN ================= */
@media(max-width:500px){
.container{
width:90%;
}
}

</style>

</head>

<body>

<div class="container">

<h1>🍽 Checkout</h1>

<form action="checkout" method="post">

<label>Customer Name</label>
<input type="text" name="customerName" placeholder="Enter Your Name" required>

<label>Mobile Number</label>
<input type="text" name="phone" placeholder="Enter Mobile Number" required>

<label>Delivery Address</label>
<textarea name="address" rows="4" placeholder="Enter Delivery Address" required></textarea>

<div class="total">
Total Amount : ₹ <%= cart.getTotalAmount() %>
</div>

<button type="submit">
🚀 Place Order
</button>

</form>

</div>

</body>
</html>