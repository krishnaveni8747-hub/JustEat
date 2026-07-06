# JustEat
# 🍽️ Just Eat – Online Food Delivery System

A full-stack **Java Web Development** project that allows users to browse restaurants, view menus, add food items to a cart, place orders, and view their order history.

This project was built using **Java EE (Servlets & JSP)** following the MVC architecture.

---

# 📌 Features

## 👤 User Module

- User Registration
- User Login & Logout
- Session Management
- Profile Information

## 🍴 Restaurant Module

- View All Restaurants
- Search Restaurants
- Restaurant Details
- Restaurant Ratings
- Delivery Time

## 🍕 Menu Module

- View Restaurant Menu
- Food Images
- Food Description
- Food Categories
- Food Prices

## 🛒 Cart Module

- Add Items to Cart
- Update Quantity
- Remove Items
- Calculate Total Amount

## 💳 Checkout Module

- Enter Delivery Address
- Place Order
- Generate Order
- Clear Cart After Order

## 📦 Order Module

- Order History
- View Previous Orders
- Order Status
- Order Date

---

# 🛠️ Technologies Used

## Backend

- Java 17
- Jakarta Servlet
- JSP
- JDBC

## Frontend

- HTML5
- CSS3
- JavaScript

## Database

- MySQL 8.x

## Server

- Apache Tomcat 10.1

## Build Tool

- Maven

## IDE

- Eclipse IDE

---

# 🏗️ Project Architecture

MVC (Model View Controller)

```
Client
   │
   ▼
Servlet (Controller)
   │
   ▼
DAO Layer
   │
   ▼
JDBC
   │
   ▼
MySQL Database
```

---

# 📂 Project Structure

```
JustEat/

├── src/main/java
│
├── controller/
│   ├── LoginServlet
│   ├── SignupServlet
│   ├── HomeServlet
│   ├── MenuServlet
│   ├── AddToCartServlet
│   ├── CartServlet
│   ├── UpdateCartServlet
│   ├── RemoveCartServlet
│   ├── CheckoutServlet
│   ├── OrderHistoryServlet
│   └── LogoutServlet
│
├── dao/
├── dao/impl/
├── model/
├── DBUtil/
│
└── src/main/webapp
    ├── login.jsp
    ├── signup.jsp
    ├── home.jsp
    ├── menu.jsp
    ├── cart.jsp
    ├── checkout.jsp
    ├── orderSuccess.jsp
    └── myorders.jsp
```

---

# 🗄️ Database Tables

- user
- restaurant
- menu
- orders
- order_item

---

# 🚀 How to Run the Project

1. Clone the repository

```bash
git clone https://github.com/krishnaveni8747-hub/JustEat.git
```

2. Import the project into Eclipse as a Maven Project.

3. Configure Apache Tomcat 10.1.

4. Create a MySQL database:

```sql
CREATE DATABASE just_eat;
```

5. Execute all SQL scripts to create the required tables.

6. Update the database credentials in the DB connection class.

Example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/just_eat";
private static final String USERNAME = "root";
private static final String PASSWORD = "root";
```

7. Clean and Build the project.

8. Run the project on Apache Tomcat.

---

# 📷 Screens

- Login Page
- Signup Page
- Home Page
- Restaurant Page
- Menu Page
- Cart Page
- Checkout Page
- Order Success Page
- Order History Page

---

# 📚 Learning Outcomes

This project helped in understanding:

- MVC Architecture
- Java Servlets
- JSP
- JDBC
- Session Management
- CRUD Operations
- Maven Project Structure
- MySQL Database Design
- Responsive UI Design

---

# 🔮 Future Enhancements

- Payment Gateway Integration
- Email Notifications
- Admin Dashboard
- Restaurant Dashboard
- Food Search
- Coupons & Offers
- Wishlist
- Live Order Tracking
- Customer Reviews
- OTP Authentication

---

# 👩‍💻 Author

**Krishnaveni S**

Java Full Stack Developer

---

# ⭐ If you like this project

Please consider giving this repository a ⭐ on GitHub!
