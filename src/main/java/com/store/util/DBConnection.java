
package com.store.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database configuration
    private static final String URL =
            "jdbc:mysql://localhost:3306/fashine";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "";

    // Establish database connection
    public static Connection getConnection() throws SQLException {

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC Driver is not available.", e
            );
        }

        try {
            // Establish connection with MySQL
            Connection con = DriverManager.getConnection(
                    URL, USERNAME, PASSWORD
            );

            System.out.println(
                    "SUCCESS: MySQL database connected successfully!"
            );

            return con;

        } catch (SQLException e) {

            System.err.println(
                    "ERROR: Unable to connect to MySQL database."
            );

            System.err.println("Reason: " + e.getMessage());

            throw e;
        }
    }
}