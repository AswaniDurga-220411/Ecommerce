
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.ContactMessage;

public interface ContactMessageDAO {

    // Save a customer contact message
    boolean saveMessage(ContactMessage contactMessage)
            throws SQLException;

    // Retrieve a message using its ID
    ContactMessage getMessageById(int messageId)
            throws SQLException;

    // Retrieve all messages submitted by a customer
    List<ContactMessage> getMessagesByUserId(int userId)
            throws SQLException;
}
