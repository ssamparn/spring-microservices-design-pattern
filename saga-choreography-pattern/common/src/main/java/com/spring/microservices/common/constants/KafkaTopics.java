package com.spring.microservices.common.constants;

public class KafkaTopics {

    public static final String ORDER_CREATED_EVENTS_TOPIC = "order-created-events";

    public static final String PAYMENT_COMPLETED_EVENTS_TOPIC = "payment-completed-events";
    public static final String PAYMENT_FAILED_EVENTS_TOPIC = "payment-failed-events";

    public static final String INVENTORY_CONFIRMED_EVENTS_TOPIC = "inventory-confirmed-events";
    public static final String INVENTORY_REJECTED_EVENTS_TOPIC = "inventory-rejected-events";
}
