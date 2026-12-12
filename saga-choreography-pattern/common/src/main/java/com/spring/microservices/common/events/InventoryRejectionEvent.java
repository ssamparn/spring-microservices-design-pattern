package com.spring.microservices.common.events;

/**
 * This event is published by the inventory service when the inventory is rejected for an order by the user.
 * */
public record InventoryRejectionEvent(String orderId,
                                      String productId,
                                      boolean isProductAvailableInInventory,
                                      String userId) {
}
