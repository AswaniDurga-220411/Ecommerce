
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.CartItem;

public interface CartItemDAO {

    // Add a product to the cart
    boolean addCartItem(CartItem cartItem) throws SQLException;

    // Retrieve all items in a particular cart
    List<CartItem> getCartItems(int cartId) throws SQLException;

    // Update the quantity of a cart item
    boolean updateCartItemQuantity(int cartItemId, int quantity)
            throws SQLException;

    // Remove an item from the cart
    boolean removeCartItem(int cartItemId) throws SQLException;

    // Remove all items from a cart
    boolean clearCart(int cartId) throws SQLException;

    // Get the total number of items in a cart
    int getCartItemCount(int cartId) throws SQLException;
}
