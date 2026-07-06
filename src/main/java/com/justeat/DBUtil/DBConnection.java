package com.justeat.DBUtil;

//Import JDBC classes
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
* ==========================================================
* Class Name : DBConnection
* Purpose    : Create and return a connection to MySQL
* Author     : Just Eat Project
* ==========================================================
*/
public class DBConnection {

 // Database URL
 // Format:
 // jdbc:mysql://<host>:<port>/<database_name>
 private static final String URL =
         "jdbc:mysql://localhost:3306/just_eat";

 // MySQL username
 private static final String USERNAME = "root";

 // MySQL password
 // Replace with your own password
 private static final String PASSWORD = "root";

 /*
  * ----------------------------------------------------------
  * Method Name : getConnection()
  * Purpose     : Returns a Connection object
  * Return Type : Connection
  * ----------------------------------------------------------
  */
 public static Connection getConnection() {

     Connection connection = null;

     try {

         // Load MySQL JDBC Driver
         Class.forName("com.mysql.cj.jdbc.Driver");

         // Establish connection with database
         connection = DriverManager.getConnection(
                 URL,
                 USERNAME,
                 PASSWORD);

     }
     catch (ClassNotFoundException e) {

         System.out.println("MySQL Driver Not Found!");
         e.printStackTrace();

     }
     catch (SQLException e) {

         System.out.println("Database Connection Failed!");
         e.printStackTrace();

     }

     return connection;
 }

}


