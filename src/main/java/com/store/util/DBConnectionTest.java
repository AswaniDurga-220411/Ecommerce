
package com.store.util;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null) {
                System.out.println("Connection Test Passed!");
                System.out.println("Connection closed successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Connection Test Failed!");
            e.printStackTrace();

        }
    }
}