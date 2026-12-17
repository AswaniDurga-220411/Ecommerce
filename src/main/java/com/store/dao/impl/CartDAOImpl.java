
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.store.dao.CartDAO;
import com.store.model.Cart;
import com.store.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    // Create a cart for a user
    @Override
    public boolean createCart(Cart cart) throws SQLException {

        String sql = "INSERT INTO cart (user_id) VALUES (?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cart.getUserId());

            return ps.executeUpdate() > 0;
        }
    }

    // Get cart by user ID
    @Override
    public Cart getCartByUserId(int userId) throws SQLException {

        String sql = "SELECT * FROM cart WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToCart(rs);
                }
            }
        }

        return null;
    }

    // Get cart by cart ID
    @Override
    public Cart getCartById(int cartId) throws SQLException {

        String sql = "SELECT * FROM cart WHERE cart_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToCart(rs);
                }
            }
        }

        return null;
    }

    // Delete cart
    @Override
    public boolean deleteCart(int cartId) throws SQLException {

        String sql = "DELETE FROM cart WHERE cart_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert ResultSet into Cart object
    private Cart mapResultSetToCart(ResultSet rs) throws SQLException {

        Cart cart = new Cart();

        cart.setCartId(rs.getInt("cart_id"));
        cart.setUserId(rs.getInt("user_id"));
        cart.setCreatedAt(rs.getTimestamp("created_at"));

        return cart;
    }
}
