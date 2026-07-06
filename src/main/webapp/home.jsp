<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.justeat.model.Restaurant"%>
<%@ page import="com.justeat.model.User"%>
<%@ page import="com.justeat.model.Cart"%>

<%
User user = (User) session.getAttribute("loggedInUser");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

List<Restaurant> restaurantList =
(List<Restaurant>) request.getAttribute("restaurantList");

Cart cart =
(Cart) session.getAttribute("cart");

int cartCount = 0;

if(cart != null){
    cartCount = cart.getItems().size();
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Just Eat | Home</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<style>

/* RESET */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background: linear-gradient(-45deg,#e0f2fe,#dbeafe,#fff7ed,#f5f3ff);
    background-size: 400% 400%;
    animation: bgMove 15s ease infinite;
    overflow-x:hidden;
}

@keyframes bgMove{
    0%{background-position:0% 50%;}
    50%{background-position:100% 50%;}
    100%{background-position:0% 50%;}
}

/* HEADER */
.header{
    height:85px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:0 50px;
    background:linear-gradient(90deg,#2563eb,#0ea5e9);
    color:white;
    position:sticky;
    top:0;
    z-index:999;
    box-shadow:0 10px 25px rgba(0,0,0,.2);
}

.logo{
    font-size:32px;
    font-weight:bold;
}

.logo span{
    color:#fde047;
}

.nav{
    display:flex;
    gap:25px;
    align-items:center;
}

.nav a{
    text-decoration:none;
    color:white;
    font-size:16px;
}

/* CART */
.cart-badge{
    background:red;
    padding:3px 8px;
    border-radius:50%;
    font-size:12px;
}

/* PROFILE */
.profile-wrapper{
    position:relative;
}

.profile-icon{
    font-size:22px;
    cursor:pointer;
    background:white;
    color:#2563eb;
    padding:6px 10px;
    border-radius:50%;
}

.profile-dropdown{
    display:none;
    position:absolute;
    right:0;
    top:45px;
    width:230px;
    background:white;
    color:#333;
    padding:15px;
    border-radius:10px;
    box-shadow:0 8px 20px rgba(0,0,0,.2);
}

.profile-dropdown p{
    font-size:14px;
    margin:6px 0;
}

/* LOGOUT */
.logout{
    background:white;
    color:#2563eb;
    padding:8px 18px;
    border-radius:20px;
    text-decoration:none;
}

/* FOOD STRIP */
.food-strip{
    width:100%;
    overflow:hidden;
    background:#fff3cd;
    padding:10px 0;
    white-space:nowrap;
}

.food-track{
    display:inline-block;
    animation:slideFood 22s linear infinite;
    font-size:22px;
}

@keyframes slideFood{
    from{transform:translateX(100%);}
    to{transform:translateX(-100%);}
}

/* SEARCH */
.search-box{
    width:95%;
    margin:20px auto;
    text-align:center;
}

.search-box input{
    width:60%;
    padding:12px;
    border-radius:25px;
    border:none;
    box-shadow:0 5px 15px rgba(0,0,0,.1);
}

.search-box button{
    padding:12px 25px;
    border:none;
    background:#2563eb;
    color:white;
    border-radius:25px;
    cursor:pointer;
}

/* HERO */
.hero{
    width:85%;
    margin:20px auto;
    background:white;
    border-radius:18px;
    padding:25px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 10px 25px rgba(0,0,0,.1);
}

.hero-left h1{
    font-size:34px;
    color:#2563eb;
}

.hero-left p{
    font-size:15px;
    color:#555;
}

.hero-right{
    font-size:80px;
}

/* RESTAURANTS */
.container{
    width:85%;
    margin:30px auto;
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(280px,1fr));
    gap:20px;
}

.card{
    background:white;
    border-radius:18px;
    overflow:hidden;
    box-shadow:0 8px 20px rgba(0,0,0,.1);
}

.card img{
    width:100%;
    height:180px;
    object-fit:cover;
}

.card-body{
    padding:18px;
}

.card-body h2{
    color:#2563eb;
    font-size:20px;
}

.card-body p{
    font-size:14px;
    color:#555;
    margin:6px 0;
}

.view-btn{
    display:inline-block;
    margin-top:10px;
    padding:10px 20px;
    background:#2563eb;
    color:white;
    border-radius:20px;
    text-decoration:none;
}

</style>
</head>

<body>

<!-- HEADER -->
<div class="header">

    <div class="logo">🍽 <span>Just Eat</span></div>

    <div class="nav">

        <a href="<%=request.getContextPath()%>/home">🏠 Home</a>

        <a href="<%=request.getContextPath()%>/cart">
            🛒 Cart <span class="cart-badge"><%= cartCount %></span>
        </a>

        <a href="<%=request.getContextPath()%>/orders">📦 Orders</a>

        <!-- PROFILE -->
        <div class="profile-wrapper">
            <div class="profile-icon" onclick="toggleProfile()">👤</div>

            <div class="profile-dropdown" id="profileBox">
                <p><b>Name:</b> <%= user.getFullName() %></p>
                <p><b>Email:</b> <%= user.getEmail() %></p>
                <p><b>Phone:</b> <%= user.getPhone() %></p>
                <p><b>Address:</b> <%= user.getAddress() %></p>
            </div>
        </div>

    </div>

    <a class="logout" href="<%=request.getContextPath()%>/logout">Logout</a>

</div>

<!-- FOOD STRIP -->
<div class="food-strip">
    <div class="food-track">
        🍕 Pizza 🍔 Burger 🍟 Fries 🌮 Taco 🍜 Noodles 🍛 Biryani 🍗 Chicken 🍦 Ice Cream ........
    </div>
</div>

<!-- SEARCH (FIXED POSITION) -->
<div class="search-box">
    <form action="<%=request.getContextPath()%>/home" method="get">
        <input type="text" name="keyword" placeholder="Search restaurants...">
        <button>Search</button>
    </form>
</div>

<!-- HERO -->
<div class="hero">

    <div class="hero-left">
        <h1>Welcome, <%= user.getFullName() %> 👋</h1>
        <p>Discover delicious food and best restaurants near you.</p>
    </div>

    <div class="hero-right">🍕🍔</div>

</div>

<!-- RESTAURANTS -->
<div class="container">

<%
if(restaurantList != null && !restaurantList.isEmpty()){
    for(Restaurant restaurant : restaurantList){
%>

<div class="card">

    <img src="<%=restaurant.getImageUrl()%>">

    <div class="card-body">

        <h2><%=restaurant.getRestaurantName()%></h2>

        <p>🍽 Cuisine: <%=restaurant.getCuisineType()%></p>
        <p>⭐ Rating: <%=restaurant.getRating()%> / 5</p>
        <p>🛵 Delivery: <%=restaurant.getDeliveryTime()%> min</p>
        <p>📍 <%=restaurant.getAddress()%></p>

        <a class="view-btn"
           href="<%=request.getContextPath()%>/menu?restaurantId=<%=restaurant.getRestaurantId()%>">
           View Menu
        </a>

    </div>

</div>

<%
    }
}
%>

</div>

<script>
function toggleProfile(){
    var box = document.getElementById("profileBox");
    box.style.display = (box.style.display === "block") ? "none" : "block";
}
</script>

</body>
</html>