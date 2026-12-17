
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.store.dao.CartItemDAO;
import com.store.model.CartItem;
import com.store.util.DBConnection;

public class CartItemDAOImpl implements CartItemDAO {

    // Add product to cart
    @Override
    public boolean addCartItem(CartItem cartItem) throws SQLException {

        String sql = "INSERT INTO cart_items "
                + "(cart_id, product_id, quantity) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE quantity = quantity + VALUES(quantity)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartItem.getCartId());
            ps.setInt(2, cartItem.getProductId());
            ps.setInt(3, cartItem.getQuantity());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all items in a cart
    @Override
    public List<CartItem> getCartItems(int cartId) throws SQLException {

        List<CartItem> cartItems = new ArrayList<>();

        String sql = "SELECT * FROM cart_items WHERE cart_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    cartItems.add(mapResultSetToCartItem(rs));
                }
            }
        }

        return cartItems;
    }

    // Update quantity of a cart item
    @Override
    public boolean updateCartItemQuantity(int cartItemId, int quantity)
            throws SQLException {

        String sql = "UPDATE cart_items SET quantity = ? "
                + "WHERE cart_item_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Remove one item from cart
    @Override
    public boolean removeCartItem(int cartItemId) throws SQLException {

        String sql = "DELETE FROM cart_items WHERE cart_item_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Clear all items from a cart
    @Override
    public boolean clearCart(int cartId) throws SQLException {

        String sql = "DELETE FROM cart_items WHERE cart_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            return ps.executeUpdate() >= 0;
        }
    }

    // Get number of different products in cart
    @Override
    public int getCartItemCount(int cartId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM cart_items WHERE cart_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Convert ResultSet into CartItem object
    private CartItem mapResultSetToCartItem(ResultSet rs)
            throws SQLException {

        CartItem cartItem = new CartItem();

        cartItem.setCartItemId(rs.getInt("cart_item_id"));
        cartItem.setCartId(rs.getInt("cart_id"));
        cartItem.setProductId(rs.getInt("product_id"));
        cartItem.setQuantity(rs.getInt("quantity"));

        return cartItem;
    }
}
