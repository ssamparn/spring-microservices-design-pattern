package com.spring.microservices.common.events;

/**
 * This event is published by the inventory service when the inventory is confirmed for an order by the user.
 * */
public record InventoryConfirmedEvent(String orderId,
                                      String productId,
                                      boolean isProductAvailableInInventory,
                                      int paymentAmount,
                                      int quantity,
                                      String userId) {
}
