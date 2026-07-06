<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.justeat.model.Menu"%>
<%@ page import="com.justeat.model.Cart"%>

<%
List<Menu> menuList =
(List<Menu>)request.getAttribute("menuList");

/* SAFE restaurantId */
String restaurantId = request.getParameter("restaurantId");
if(restaurantId == null || restaurantId.trim().isEmpty()){
    restaurantId = "";
}

/* SUCCESS MESSAGE */
String successMessage =
(String)session.getAttribute("successMessage");

if(successMessage!=null){
    session.removeAttribute("successMessage");
}

/* CART COUNT (✔ NEW FIX) */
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
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Just Eat | Menu</title>

<style>

/* KEEP YOUR STYLE SAME */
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

/* HEADER */
.header{
height:85px;
display:flex;
justify-content:space-between;
align-items:center;
padding:0 60px;
background:linear-gradient(90deg,#2563eb,#38bdf8);
box-shadow:0 5px 18px rgba(0,0,0,.18);
}

.logo{
font-size:34px;
font-weight:bold;
color:white;
}

.nav{
display:flex;
gap:18px;
align-items:center;
}

.nav a{
text-decoration:none;
color:white;
padding:11px 22px;
border-radius:30px;
font-size:17px;
}

/* CART BADGE (✔ NEW FIX) */
.cart-badge{
background:red;
color:white;
padding:3px 8px;
border-radius:50%;
font-size:12px;
margin-left:5px;
}

/* TITLE */
.title{
width:92%;
margin:35px auto;
background:white;
padding:30px;
border-radius:20px;
text-align:center;
}

.title h1{
color:#2563eb;
font-size:38px;
}

/* MENU */
.container{
width:92%;
margin:auto;
display:grid;
grid-template-columns:repeat(auto-fit,minmax(330px,1fr));
gap:35px;
padding-bottom:60px;
}

.card{
background:white;
border-radius:22px;
overflow:hidden;
box-shadow:0 8px 25px rgba(0,0,0,.12);
}

.card img{
width:100%;
height:240px;
object-fit:cover;
}

.card-body{
padding:24px;
}

.price{
font-size:28px;
font-weight:bold;
color:#059669;
}

.quantity{
width:80px;
padding:10px;
border:2px solid #bfdbfe;
border-radius:10px;
}

.addBtn{
background:linear-gradient(90deg,#2563eb,#38bdf8);
border:none;
padding:13px 24px;
color:white;
border-radius:30px;
cursor:pointer;
}

/* ✔ FIX POPUP */
.popup{
position:fixed;
top:20px;
right:20px;
background:#16a34a;
color:white;
padding:15px 25px;
border-radius:12px;
box-shadow:0 10px 25px rgba(0,0,0,.2);
z-index:9999;
animation:slideIn .4s ease;
}

@keyframes slideIn{
from{transform:translateX(120px);opacity:0;}
to{transform:translateX(0);opacity:1;}
}

/* EMPTY */
.empty{
text-align:center;
font-size:32px;
color:red;
margin-top:70px;
}

.footer{
background:#2563eb;
color:white;
text-align:center;
padding:25px;
margin-top:50px;
}

</style>

</head>

<body>

<!-- ✔ POPUP -->
<%
if(successMessage != null){
%>

<div class="popup" id="popup">
<%=successMessage%>
</div>

<%
}
%>

<!-- HEADER -->
<div class="header">

<div class="logo">🍽 Just Eat</div>

<div class="nav">

<a href="<%=request.getContextPath()%>/home">🏠 Home</a>

<a href="<%=request.getContextPath()%>/cart">
🛒 Cart
<span class="cart-badge"><%=cartCount%></span>
</a>

<a href="<%=request.getContextPath()%>/logout">Logout</a>

</div>

</div>

<!-- TITLE -->
<div class="title">
<h1>Explore Delicious Foods</h1>
<p>Fresh • Healthy • Fast Delivery 🚀</p>
</div>

<!-- MENU -->
<div class="container">

<%
if(menuList!=null && !menuList.isEmpty()){
    for(Menu menu : menuList){
%>

<div class="card">

<img src="<%=menu.getImageUrl()%>">

<div class="card-body">

<h2><%=menu.getItemName()%></h2>

<p class="description"><%=menu.getDescription()%></p>

<div class="price">₹ <%=menu.getPrice()%></div>

<form action="<%=request.getContextPath()%>/addToCart" method="post">

<input type="hidden" name="menuId" value="<%=menu.getMenuId()%>">
<input type="hidden" name="restaurantId" value="<%=restaurantId%>">

<input class="quantity" type="number" name="quantity" value="1" min="1">

<button class="addBtn" type="submit">🛒 Add To Cart</button>

</form>

</div>

</div>

<%
    }
}else{
%>

<div class="empty">😔 No Menu Items Available</div>

<%
}
%>

</div>

<!-- FOOTER -->
<div class="footer">
© 2026 Just Eat ❤️
</div>

<!-- ✔ AUTO HIDE POPUP -->
<script>
setTimeout(() => {
    let popup = document.getElementById("popup");
    if(popup){
        popup.style.display = "none";
    }
}, 2000);
</script>

</body>
</html>