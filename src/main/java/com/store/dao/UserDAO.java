
package com.store.dao;

import java.sql.SQLException;
import com.store.model.User;

public interface UserDAO {

    // Register a new customer
    boolean registerUser(User user) throws SQLException;

    // Find a customer using email
    User getUserByEmail(String email) throws SQLException;

    // Find a customer using user ID
    User getUserById(int userId) throws SQLException;

    // Update customer profile details
    boolean updateUser(User user) throws SQLException;
}
