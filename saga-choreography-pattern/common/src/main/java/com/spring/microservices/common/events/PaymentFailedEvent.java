package com.spring.microservices.common.events;

/**
 * This event is published by the payment service when the payment fails for an order by the user.
 * */
public record PaymentFailedEvent(String orderId,
                                 String paymentId,
                                 boolean isPaymentSuccessful,
                                 String userId,
                                 String productId,
                                 int quantity,
                                 String failureReason) {
}
