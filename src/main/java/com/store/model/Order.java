
package com.store.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Order {

    // Variables corresponding to database columns
    private int orderId;
    private int userId;
    private int addressId;
    private BigDecimal totalAmount;
    private String orderStatus;
    private Timestamp orderedAt;

    // Default constructor
    public Order() {
    }

    // Parameterized constructor
    public Order(int userId, int addressId,
                 BigDecimal totalAmount, String orderStatus) {

        this.userId = userId;
        this.addressId = addressId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Timestamp getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(Timestamp orderedAt) {
        this.orderedAt = orderedAt;
    }
}