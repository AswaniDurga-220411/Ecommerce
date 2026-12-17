
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.OrderItem;

public interface OrderItemDAO {

    // Add a product to an order
    boolean addOrderItem(OrderItem orderItem) throws SQLException;

    // Retrieve all items belonging to an order
    List<OrderItem> getOrderItemsByOrderId(int orderId)
            throws SQLException;

    // Retrieve one order item using its ID
    OrderItem getOrderItemById(int orderItemId)
            throws SQLException;

    // Delete an order item
    boolean deleteOrderItem(int orderItemId) throws SQLException;
}