
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.store.dao.PasswordResetTokenDAO;
import com.store.util.DBConnection;

public class PasswordResetTokenDAOImpl
        implements PasswordResetTokenDAO {

    // Save a new password reset token
    @Override
    public boolean saveToken(int userId, String token)
            throws SQLException {

        String sql =
                "INSERT INTO password_reset_tokens "
              + "(user_id, token, expiry_time, is_used) "
              + "VALUES (?, ?, DATE_ADD(NOW(), INTERVAL 15 MINUTE), FALSE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, token);

            return ps.executeUpdate() > 0;
        }
    }

    // Find user ID using a valid and unexpired token
    @Override
    public Integer getUserIdByValidToken(String token)
            throws SQLException {

        String sql =
                "SELECT user_id FROM password_reset_tokens "
              + "WHERE token = ? "
              + "AND expiry_time > NOW() "
              + "AND is_used = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, token);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }
        }

        return null;
    }

    // Mark a token as used
    @Override
    public boolean markTokenAsUsed(String token)
            throws SQLException {

        String sql =
                "UPDATE password_reset_tokens "
              + "SET is_used = TRUE "
              + "WHERE token = ? "
              + "AND expiry_time > NOW() "
              + "AND is_used = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, token);

            return ps.executeUpdate() > 0;
        }
    }

    // Update customer's password
    @Override
    public boolean updatePassword(int userId, String newPassword)
            throws SQLException {

        String sql =
                "UPDATE users SET password = ? "
              + "WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete expired or already-used tokens
    @Override
    public boolean deleteExpiredTokens()
            throws SQLException {

        String sql =
                "DELETE FROM password_reset_tokens "
              + "WHERE expiry_time <= NOW() "
              + "OR is_used = TRUE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            return ps.executeUpdate() >= 0;
        }
    }
}
