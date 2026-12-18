package com.spring.microservices.common.model.order;

import com.spring.microservices.common.constants.OrderStatus;

public class Order {
    private String orderId;
    private String productId;
    private int quantity;
    private OrderStatus orderStatus;
    private String userId;

    private Order(String orderId, String productId, int quantity, OrderStatus orderStatus, String userId) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.orderStatus = orderStatus;
        this.userId = userId;
    }

    public static Order of(String orderId, String productId, int quantity, OrderStatus orderStatus, String userId) {
        return new Order(orderId, productId, quantity, orderStatus, userId);
    }
}
