<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.justeat.model.Order"%>
<%@ page import="com.justeat.model.Cart"%>

<%
List<Order> orderList =
(List<Order>) request.getAttribute("orderList");

Cart cart = (Cart) session.getAttribute("cart");

int cartCount = 0;

if(cart != null && cart.getItems() != null){
    cartCount = cart.getItems().size();
}
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<meta name="viewport"
content="width=device-width, initial-scale=1.0">

<title>Just Eat | My Orders</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',sans-serif;
}

body{

background:linear-gradient(-45deg,
#e0f2fe,
#dbeafe,
#fff7ed,
#f5f3ff);

background-size:400% 400%;

animation:bgMove 12s ease infinite;

min-height:100vh;

}

@keyframes bgMove{

0%{
background-position:0% 50%;
}

50%{
background-position:100% 50%;
}

100%{
background-position:0% 50%;
}

}

/* ================= HEADER ================= */

.header{

height:85px;

background:linear-gradient(90deg,#2563eb,#38bdf8);

display:grid;

grid-template-columns:1fr auto 1fr;

align-items:center;

padding:0 40px;

box-shadow:0 5px 15px rgba(0,0,0,.2);

}

.logo{

justify-self:center;

font-size:36px;

font-weight:bold;

color:white;

letter-spacing:1px;

}

.logo span{

color:#ffe066;

}

.nav{

justify-self:end;

display:flex;

align-items:center;

gap:20px;

}

.nav a{

text-decoration:none;

color:white;

font-size:17px;

font-weight:bold;

padding:10px 18px;

border-radius:30px;

transition:.3s;

}

.nav a:hover{

background:rgba(255,255,255,.18);

}

.cart-badge{

background:red;

color:white;

padding:3px 8px;

border-radius:50%;

font-size:12px;

margin-left:5px;

}

/* ================= TITLE ================= */

.title{

text-align:center;

font-size:40px;

color:#1e40af;

margin:35px 0;

font-weight:bold;

}

/* ================= CONTAINER ================= */

.container{

width:90%;

margin:auto;

display:flex;

flex-direction:column;

gap:25px;

padding-bottom:60px;

}

/* ================= ORDER CARD ================= */

.order-card{

background:white;

border-radius:20px;

padding:25px;

box-shadow:0 10px 25px rgba(37,99,235,.15);

transition:.3s;

border-left:8px solid #2563eb;

}

.order-card:hover{

transform:translateY(-8px);

box-shadow:0 20px 40px rgba(37,99,235,.25);

}

.order-header{

display:flex;

justify-content:space-between;

align-items:center;

padding-bottom:18px;

margin-bottom:18px;

border-bottom:2px solid #e0f2fe;

}

.order-id{

font-size:24px;

font-weight:bold;

color:#2563eb;

}

.status{

padding:10px 20px;

border-radius:30px;

background:#22c55e;

color:white;

font-weight:bold;

font-size:15px;

}

.order-body{

display:grid;

grid-template-columns:repeat(auto-fit,minmax(220px,1fr));

gap:18px;

}

.info{

background:#f8fbff;

padding:18px;

border-radius:15px;

}

.info h3{

color:#2563eb;

margin-bottom:8px;

font-size:18px;

}

.info p{

font-size:17px;

color:#555;

}

.empty{

margin-top:80px;

text-align:center;

font-size:30px;

color:#2563eb;

font-weight:bold;

}

.home-btn{

display:inline-block;

margin-top:40px;

padding:15px 35px;

background:linear-gradient(90deg,#2563eb,#38bdf8);

color:white;

text-decoration:none;

border-radius:35px;

font-size:18px;

font-weight:bold;

transition:.3s;

}

.home-btn:hover{

transform:scale(1.05);

}

.footer{

margin-top:60px;

background:#2563eb;

color:white;

text-align:center;

padding:22px;

font-size:17px;

}

@media(max-width:768px){

.header{

grid-template-columns:1fr;

height:auto;

padding:20px;

gap:15px;

}

.logo{

justify-self:center;

}

.nav{

justify-self:center;

flex-wrap:wrap;

justify-content:center;

}

.order-header{

flex-direction:column;

gap:15px;

}

}

</style>

</head>

<body>

<!-- HEADER -->

<div class="header">

<div></div>

<div class="logo">
🍽 <span>Just Eat</span>
</div>

<div class="nav">

<a href="<%=request.getContextPath()%>/home">
🏠 Home
</a>

<a href="<%=request.getContextPath()%>/cart">
🛒 Cart
<span class="cart-badge">
<%=cartCount%>
</span>
</a>

<a href="<%=request.getContextPath()%>/logout">
Logout
</a>

</div>

</div>

<h1 class="title">
📦 My Orders
</h1>

<div class="container">
<%

if(orderList != null && !orderList.isEmpty()){

    for(Order order : orderList){

%>

<div class="order-card">

    <div class="order-header">

        <div class="order-id">

            Order #<%=order.getOrderId()%>

        </div>

        <div class="status">

            <%=order.getOrderStatus()%>

        </div>

    </div>

    <div class="order-body">

        <div class="info">

            <h3>💰 Total Amount</h3>

            <p>

                ₹ <%=order.getTotalAmount()%>

            </p>

        </div>

        <div class="info">

            <h3>📅 Order Date</h3>

            <p>

                <%=order.getOrderDate()%>

            </p>

        </div>

        <div class="info">

            <h3>👤 User ID</h3>

            <p>

                <%=order.getUserId()%>

            </p>

        </div>

    </div>

</div>

<%

    }

}else{

%>

<div class="empty">

    😔 You haven't placed any orders yet.

    <br><br>

    <a href="<%=request.getContextPath()%>/home"
       class="home-btn">

        🍽 Continue Shopping

    </a>

</div>

<%

}

%>

<div style="text-align:center;">

    <a href="<%=request.getContextPath()%>/home"
       class="home-btn">

        🏠 Back to Home

    </a>

</div>

</div>

<div class="footer">

    <h3>🍽 Just Eat</h3>

    <br>

    <p>

        Fresh Food • Fast Delivery • Best Restaurants

    </p>

    <br>

    <p>

        ❤️ Thank you for ordering with Just Eat ❤️

    </p>

    <br>

    <p>

        © 2026 Just Eat. All Rights Reserved.

    </p>

</div>

</body>

</html>
