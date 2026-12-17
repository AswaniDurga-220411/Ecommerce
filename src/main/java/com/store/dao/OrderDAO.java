
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.Order;

public interface OrderDAO {

    // Place a new order
    boolean placeOrder(Order order) throws SQLException;

    // Retrieve an order using its ID
    Order getOrderById(int orderId) throws SQLException;

    // Retrieve all orders placed by a customer
    List<Order> getOrdersByUserId(int userId) throws SQLException;

    // Update the status of an order
    boolean updateOrderStatus(int orderId, String orderStatus)
            throws SQLException;

    // Cancel an order
    boolean cancelOrder(int orderId, int userId) throws SQLException;
}
