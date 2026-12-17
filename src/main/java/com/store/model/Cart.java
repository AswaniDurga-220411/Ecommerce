
package com.store.model;

import java.sql.Timestamp;

public class Cart {

    // Variables corresponding to database columns
    private int cartId;
    private int userId;
    private Timestamp createdAt;

    // Default constructor
    public Cart() {
    }

    // Parameterized constructor
    public Cart(int userId) {
        this.userId = userId;
    }

    // Getters and Setters
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}