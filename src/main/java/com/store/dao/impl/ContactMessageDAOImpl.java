
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.store.dao.ContactMessageDAO;
import com.store.model.ContactMessage;
import com.store.util.DBConnection;

public class ContactMessageDAOImpl implements ContactMessageDAO {

    // Save a new contact message
    @Override
    public boolean saveMessage(ContactMessage contactMessage)
            throws SQLException {

        String sql = "INSERT INTO contact_messages "
                + "(user_id, name, email, subject, message) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (contactMessage.getUserId() == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, contactMessage.getUserId());
            }

            ps.setString(2, contactMessage.getName());
            ps.setString(3, contactMessage.getEmail());
            ps.setString(4, contactMessage.getSubject());
            ps.setString(5, contactMessage.getMessage());

            return ps.executeUpdate() > 0;
        }
    }

    // Get message by message ID
    @Override
    public ContactMessage getMessageById(int messageId)
            throws SQLException {

        String sql = "SELECT * FROM contact_messages WHERE message_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, messageId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToContactMessage(rs);
                }
            }
        }

        return null;
    }

    // Get all messages submitted by a particular user
    @Override
    public List<ContactMessage> getMessagesByUserId(int userId)
            throws SQLException {

        List<ContactMessage> messages = new ArrayList<>();

        String sql = "SELECT * FROM contact_messages "
                + "WHERE user_id = ? ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    messages.add(mapResultSetToContactMessage(rs));
                }
            }
        }

        return messages;
    }

    // Convert ResultSet into ContactMessage object
    private ContactMessage mapResultSetToContactMessage(ResultSet rs)
            throws SQLException {

        ContactMessage contactMessage = new ContactMessage();

        contactMessage.setMessageId(rs.getInt("message_id"));

        int userId = rs.getInt("user_id");

        if (rs.wasNull()) {
            contactMessage.setUserId(null);
        } else {
            contactMessage.setUserId(userId);
        }

        contactMessage.setName(rs.getString("name"));
        contactMessage.setEmail(rs.getString("email"));
        contactMessage.setSubject(rs.getString("subject"));
        contactMessage.setMessage(rs.getString("message"));
        contactMessage.setCreatedAt(rs.getTimestamp("created_at"));

        return contactMessage;
    }
}
