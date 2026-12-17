
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.store.dao.PaymentDAO;
import com.store.model.Payment;
import com.store.util.DBConnection;

public class PaymentDAOImpl implements PaymentDAO {

    // Save payment details
    @Override
    public boolean savePayment(Payment payment) throws SQLException {

        String sql = "INSERT INTO payments "
                + "(order_id, payment_method, payment_status, transaction_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getOrderId());
            ps.setString(2, payment.getPaymentMethod());
            ps.setString(3, payment.getPaymentStatus());
            ps.setString(4, payment.getTransactionId());

            return ps.executeUpdate() > 0;
        }
    }

    // Get payment by payment ID
    @Override
    public Payment getPaymentById(int paymentId) throws SQLException {

        String sql = "SELECT * FROM payments WHERE payment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToPayment(rs);
                }
            }
        }

        return null;
    }

    // Get payment by order ID
    @Override
    public Payment getPaymentByOrderId(int orderId) throws SQLException {

        String sql = "SELECT * FROM payments WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToPayment(rs);
                }
            }
        }

        return null;
    }

    // Update payment status
    @Override
    public boolean updatePaymentStatus(int paymentId, String paymentStatus)
            throws SQLException {

        String sql = "UPDATE payments SET payment_status = ? "
                + "WHERE payment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paymentStatus);
            ps.setInt(2, paymentId);

            return ps.executeUpdate() > 0;
        }
    }

    // Update transaction ID
    @Override
    public boolean updateTransactionId(int paymentId, String transactionId)
            throws SQLException {

        String sql = "UPDATE payments SET transaction_id = ? "
                + "WHERE payment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, transactionId);
            ps.setInt(2, paymentId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert ResultSet into Payment object
    private Payment mapResultSetToPayment(ResultSet rs)
            throws SQLException {

        Payment payment = new Payment();

        payment.setPaymentId(rs.getInt("payment_id"));
        payment.setOrderId(rs.getInt("order_id"));
        payment.setPaymentMethod(rs.getString("payment_method"));
        payment.setPaymentStatus(rs.getString("payment_status"));
        payment.setTransactionId(rs.getString("transaction_id"));
        payment.setPaidAt(rs.getTimestamp("paid_at"));

        return payment;
    }
}
