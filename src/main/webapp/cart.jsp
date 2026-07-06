<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.justeat.model.Cart"%>
<%@ page import="com.justeat.model.OrderItem"%>

<%
Cart cart=(Cart)session.getAttribute("cart");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Just Eat | Cart</title>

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

background:linear-gradient(135deg,#e0f2fe,#dbeafe,#f0f9ff);

min-height:100vh;

}

/*================ HEADER ================*/

.header{

height:85px;

display:flex;

justify-content:space-between;

align-items:center;

padding:0 60px;

background:linear-gradient(90deg,#2563eb,#38bdf8);

box-shadow:0 5px 18px rgba(0,0,0,.15);

}

.logo{

font-size:34px;

font-weight:bold;

color:white;

}

.nav{

display:flex;

gap:18px;

}

.nav a{

text-decoration:none;

color:white;

padding:10px 22px;

border-radius:30px;

transition:.3s;

}

.nav a:hover{

background:rgba(255,255,255,.2);

}

/*================ TITLE ================*/

.title{

width:92%;

margin:35px auto;

background:white;

padding:30px;

border-radius:20px;

box-shadow:0 8px 18px rgba(0,0,0,.1);

text-align:center;

}

.title h1{

font-size:38px;

color:#2563eb;

}

/*================ TABLE ================*/

.table-box{

width:92%;

margin:auto;

background:white;

padding:30px;

border-radius:20px;

box-shadow:0 8px 18px rgba(0,0,0,.12);

overflow:auto;

}

table{

width:100%;

border-collapse:collapse;

}

th{

background:#2563eb;

color:white;

padding:16px;

}

td{

padding:18px;

text-align:center;

border-bottom:1px solid #ddd;

}

tr:hover{

background:#f8fbff;

}

.food{

font-size:18px;

font-weight:bold;

color:#1e40af;

}

.price{

color:#059669;

font-size:18px;

font-weight:bold;

}

.qty{

width:70px;

padding:8px;

border:2px solid #bfdbfe;

border-radius:8px;

text-align:center;

outline:none;

}

/*================ BUTTONS ================*/

.btn{

border:none;

padding:11px 20px;

border-radius:30px;

cursor:pointer;

font-size:15px;

transition:.3s;

color:white;

}

.update{

background:#2563eb;

}

.update:hover{

background:#1d4ed8;

}

.remove{

background:#ef4444;

text-decoration:none;

display:inline-block;

}

.remove:hover{

background:#dc2626;

}

.total-box{

margin-top:30px;

display:flex;

justify-content:space-between;

align-items:center;

flex-wrap:wrap;

}

.total{

font-size:30px;

font-weight:bold;

color:#059669;

}

.actions{

display:flex;

gap:20px;

}

.shop{

background:#0ea5e9;

text-decoration:none;

}

.shop:hover{

background:#0284c7;

}

.checkout{

background:#16a34a;

}

.checkout:hover{

background:#15803d;

}

.empty{

text-align:center;

font-size:30px;

color:red;

padding:60px;

}

.footer{

margin-top:60px;

background:#2563eb;

padding:25px;

color:white;

text-align:center;

}

@media(max-width:768px){

.header{

flex-direction:column;

height:auto;

padding:20px;

gap:15px;

}

.total-box{

flex-direction:column;

gap:25px;

}

.actions{

flex-direction:column;

width:100%;

}

.actions a,
.actions button{

width:100%;

text-align:center;

}

}

</style>

</head>
<body>

<!-- ================= HEADER ================= -->

<div class="header">

    <div class="logo">
        🛒 Just Eat
    </div>

    <div class="nav">

        <a href="<%=request.getContextPath()%>/home">
            🏠 Home
        </a>

        <a href="<%=request.getContextPath()%>/cart">
            🛒 Cart
        </a>

        <a href="<%=request.getContextPath()%>/logout">
            Logout
        </a>

    </div>

</div>

<!-- ================= TITLE ================= -->

<div class="title">

    <h1>Your Shopping Cart</h1>

</div>

<!-- ================= CART ================= -->

<div class="table-box">

<%

if(cart==null || cart.getItems().isEmpty()){

%>

<div class="empty">

<h2>🛒 Your Cart is Empty</h2>

<br>

<a href="<%=request.getContextPath()%>/home"
class="btn shop">

Continue Shopping

</a>

</div>

<%

}else{

%>

<table>

<tr>

<th>Food Item</th>

<th>Price</th>

<th>Quantity</th>

<th>Total</th>

<th>Update</th>

<th>Remove</th>

</tr>

<%

for(OrderItem item : cart.getItems()){

%>

<tr>

<td class="food">

<%=item.getItemName()%>

</td>

<td class="price">

₹ <%=item.getPrice()%>

</td>

<td>

<form action="<%=request.getContextPath()%>/updateCart"
method="post">

<input
type="hidden"
name="menuId"
value="<%=item.getMenuId()%>">

<input
class="qty"
type="number"
name="quantity"
value="<%=item.getQuantity()%>"
min="1">

</td>

<td class="price">

₹ <%=item.getTotalPrice()%>

</td>

<td>

<button
type="submit"
class="btn update">

Update

</button>

</form>

</td>

<td>

<a
class="btn remove"
href="<%=request.getContextPath()%>/removeCart?menuId=<%=item.getMenuId()%>">

Remove

</a>

</td>

</tr>

<%

}

%>

</table>

<!-- ================= TOTAL ================= -->

<div class="total-box">

<div class="total">

Grand Total :

₹ <%=cart.getTotalAmount()%>

</div>

<div class="actions">

<a
href="<%=request.getContextPath()%>/home"
class="btn shop">

← Continue Shopping

</a>

<form
action="<%=request.getContextPath()%>/checkout"
method="get">

<button
class="btn checkout">

Proceed To Checkout →

</button>

</form>

</div>

</div>

<%

}

%>

</div>

<!-- ================= FOOTER ================= -->

<div class="footer">

<h3>

🍽 Just Eat

</h3>

<br>

Fast • Fresh • Delicious

<br><br>

© 2026 Just Eat | Online Food Delivery

</div>

</body>

</html>