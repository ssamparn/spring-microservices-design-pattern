package com.spring.microservices.common.events;

import com.spring.microservices.common.constants.OrderStatus;

import java.util.UUID;

/**
 * Will be used to send the order created event to the payment service and inventory service after an order is stored in database.
 * The order service will publish this event to the Kafka topic "order-created-events" when an order is created.
 * The payment service and inventory service will listen to this topic and process the event accordingly.
 * */
public record OrderCreatedEvent(String orderId,
                                String productId,
                                int quantity,
                                OrderStatus orderStatus,
                                UUID userId) {
}
