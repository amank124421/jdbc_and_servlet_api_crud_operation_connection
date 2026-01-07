package com.jspider.jdbc_and_servlet_api_crud_operation_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class JdbcConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/jdbc-a10";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Aman@124421";

    public static Connection getJdbcConnection() {
        try {
            // Step 1: Load the driver (optional in JDBC 4+, but good for Tomcat classloader)
           Driver driver = new Driver();
           
           DriverManager.registerDriver(driver);

            // Step 2: Create and return connection
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);

        }  catch (SQLException e) {
            System.err.println("Failed to connect to DB. Check URL, username, password.");
            e.printStackTrace();
            return null;
        }
    }
}
