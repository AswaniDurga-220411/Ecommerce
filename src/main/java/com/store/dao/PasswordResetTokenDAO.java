
package com.store.dao;

import java.sql.SQLException;

public interface PasswordResetTokenDAO {

    // Save a new password reset token
    boolean saveToken(int userId, String token)
            throws SQLException;

    // Find the user associated with a valid token
    Integer getUserIdByValidToken(String token)
            throws SQLException;

    // Mark a token as used
    boolean markTokenAsUsed(String token)
            throws SQLException;

    // Update the user's password
    boolean updatePassword(int userId, String newPassword)
            throws SQLException;

    // Delete expired or used tokens
    boolean deleteExpiredTokens()
            throws SQLException;
}
