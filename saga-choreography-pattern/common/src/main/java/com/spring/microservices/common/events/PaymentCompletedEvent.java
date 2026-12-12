package com.spring.microservices.common.events;

/**
 * This event is published by the payment service when the payment is completed successfully for an order by the user.
 * */
public record PaymentCompletedEvent(String orderId,
                                    String paymentId,
                                    boolean isPaymentSuccessful,
                                    String userId) {
}
