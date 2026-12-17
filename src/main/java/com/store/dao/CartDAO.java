
package com.store.dao;

import java.sql.SQLException;
import com.store.model.Cart;

public interface CartDAO {

    // Create a cart for a customer
    boolean createCart(Cart cart) throws SQLException;

    // Retrieve a customer's cart using user ID
    Cart getCartByUserId(int userId) throws SQLException;

    // Retrieve a cart using cart ID
    Cart getCartById(int cartId) throws SQLException;

    // Delete a customer's cart
    boolean deleteCart(int cartId) throws SQLException;
}