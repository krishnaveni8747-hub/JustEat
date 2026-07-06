<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
String message = (String) session.getAttribute("orderMessage");

if(message == null){

    message = "🎉 Your Order has been placed successfully!";

}

session.removeAttribute("orderMessage");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Order Success | Just Eat</title>

<meta name="viewport"
content="width=device-width, initial-scale=1.0">

<style>

*{

margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',sans-serif;

}

body{

background:linear-gradient(135deg,#dbeafe,#e0f2fe,#f8fbff);

display:flex;

justify-content:center;

align-items:center;

height:100vh;

}

/*================ CARD =================*/

.card{

width:650px;

background:white;

padding:50px;

border-radius:25px;

box-shadow:0 15px 40px rgba(0,0,0,.15);

text-align:center;

animation:fadeIn .8s ease;

}

@keyframes fadeIn{

from{

opacity:0;
transform:translateY(30px);

}

to{

opacity:1;
transform:translateY(0);

}

}

/*================ SUCCESS ICON =================*/

.icon{

font-size:100px;

margin-bottom:20px;

animation:bounce 1.5s infinite;

}

@keyframes bounce{

0%{transform:translateY(0);}

50%{transform:translateY(-10px);}

100%{transform:translateY(0);}

}

/*================ TEXT =================*/

h1{

color:#2563eb;

font-size:40px;

margin-bottom:20px;

}

.message{

font-size:22px;

color:#444;

line-height:35px;

margin-bottom:35px;

}

.note{

margin-top:20px;

color:#64748b;

font-size:18px;

}

/*================ BUTTONS =================*/

.buttons{

display:flex;

justify-content:center;

gap:20px;

margin-top:40px;

flex-wrap:wrap;

}

.btn{

text-decoration:none;

padding:14px 28px;

border-radius:35px;

color:white;

font-size:18px;

transition:.3s;

}

.home{

background:#2563eb;

}

.home:hover{

background:#1d4ed8;

}

.cart{

background:#38bdf8;

}

.cart:hover{

background:#0284c7;

}

/*================ FOOTER =================*/

.footer{

margin-top:40px;

font-size:16px;

color:#94a3b8;

}

@media(max-width:700px){

.card{

width:92%;

padding:35px;

}

.buttons{

flex-direction:column;

}

.btn{

width:100%;

}

}

</style>

</head>

<body>

<div class="card">

<div class="icon">

🎉

</div>

<h1>

Order Confirmed!

</h1>

<div class="message">

<%=message%>

</div>

<p class="note">

🍽 Thank you for choosing <b>Just Eat</b>.

<br><br>

Your delicious food is being prepared.

<br>

Estimated delivery time:

<b>30 - 45 Minutes</b>

</p>

<div class="buttons">

<a
href="<%=request.getContextPath()%>/home"
class="btn home">

🏠 Continue Shopping

</a>

<a
href="<%=request.getContextPath()%>/cart"
class="btn cart">

🛒 View Cart

</a>

</div>

<div class="footer">

© 2026 Just Eat | Online Food Delivery

</div>

</div>

</body>

</html>