
package com.store.util;

import java.sql.SQLException;

import com.store.dao.UserDAO;
import com.store.dao.impl.UserDAOImpl;
import com.store.model.User;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAOImpl();

        try {

            // 1. Register a new user

            String email = "test"
                    + System.currentTimeMillis()
                    + "@example.com";

            // Dummy password value for testing only
            User user = new User(
                    "Test User",
                    email,
                    "TEST_ONLY_DUMMY_VALUE",
                    "9876543210"
            );

            boolean registered = userDAO.registerUser(user);

            if (registered) {
                System.out.println("User registered successfully!");
                System.out.println("Generated ID: " + user.getUserId());
            } else {
                System.out.println("User registration failed!");
                return;
            }

            // 2. Retrieve user using email

            User emailUser = userDAO.getUserByEmail(email);

            if (emailUser != null) {
                System.out.println("\nUser retrieved by email!");
                System.out.println("Name: " + emailUser.getFullName());
                System.out.println("Email: " + emailUser.getEmail());
            } else {
                System.out.println("User not found!");
            }

            // 3. Retrieve user using ID

            User idUser = userDAO.getUserById(user.getUserId());

            if (idUser != null) {
                System.out.println("\nUser retrieved by ID!");
                System.out.println("ID: " + idUser.getUserId());
                System.out.println("Name: " + idUser.getFullName());
            } else {
                System.out.println("User not found!");
            }

            // 4. Update user details

            idUser.setFullName("Updated Test User");
            idUser.setPhone("9123456780");

            boolean updated = userDAO.updateUser(idUser);

            if (updated) {
                System.out.println("\nUser updated successfully!");
            } else {
                System.out.println("\nUser update failed!");
            }

            // 5. Verify updated details

            User updatedUser = userDAO.getUserById(user.getUserId());

            if (updatedUser != null) {
                System.out.println("\nUpdated User Details:");
                System.out.println("Name: " + updatedUser.getFullName());
                System.out.println("Phone: " + updatedUser.getPhone());
            }

        } catch (SQLException e) {

            System.out.println("Database operation failed!");
            e.printStackTrace();

        }
    }
}
