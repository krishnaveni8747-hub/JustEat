package com.justeat.DBUtil;

import java.sql.Connection;

/*
 * ==========================================================
 * Class Name : TestConnection
 * Purpose    : Test whether database connection is successful
 * ==========================================================
 */
public class TestConnection {

    public static void main(String[] args) {

        // Get connection from DBConnection class
        Connection connection = DBConnection.getConnection();

        // Check whether connection is successful
        if (connection != null) {

            System.out.println("================================");
            System.out.println(" Database Connected Successfully ");
            System.out.println("================================");

        } else {
        	

            System.out.println("================================");
            System.out.println(" Database Connection Failed ");
            System.out.println("================================");

        }

    }

}