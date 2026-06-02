package com.tap.model;

import java.sql.Timestamp;

public class order {

    private int orderId;
    private int userId;
    private int restaurantId;
    private float totalAmount;
    private String status;
    private String paymentMode;
    private Timestamp orderDate;

    // Default Constructor
    public order() {
    }

    // Constructor for Insert
    public order(int userId, int restaurantId, float totalAmount,
                 String status, String paymentMode) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMode = paymentMode;
    }

    // Constructor for Fetch
    public order(int orderId, int userId, int restaurantId,
                 float totalAmount, String status,
                 String paymentMode, Timestamp orderDate) {
        this.orderId = orderId;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMode = paymentMode;
        this.orderDate = orderDate;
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

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public String toString() {
        return "order [orderId=" + orderId +
               ", userId=" + userId +
               ", restaurantId=" + restaurantId +
               ", totalAmount=" + totalAmount +
               ", status=" + status +
               ", paymentMode=" + paymentMode +
               ", orderDate=" + orderDate + "]";
    }
}