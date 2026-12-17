
package com.store.dao;

import java.sql.SQLException;
import com.store.model.Payment;

public interface PaymentDAO {

    // Save payment details
    boolean savePayment(Payment payment) throws SQLException;

    // Retrieve payment details using payment ID
    Payment getPaymentById(int paymentId) throws SQLException;

    // Retrieve payment details using order ID
    Payment getPaymentByOrderId(int orderId) throws SQLException;

    // Update payment status
    boolean updatePaymentStatus(int paymentId, String paymentStatus)
            throws SQLException;

    // Update transaction ID
    boolean updateTransactionId(int paymentId, String transactionId)
            throws SQLException;
}