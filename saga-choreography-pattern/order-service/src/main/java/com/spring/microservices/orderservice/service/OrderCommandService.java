package com.spring.microservices.orderservice.service;

import com.spring.microservices.common.constants.KafkaTopics;
import com.spring.microservices.common.constants.OrderStatus;
import com.spring.microservices.common.events.OrderCreatedEvent;
import com.spring.microservices.common.model.order.Order;
import com.spring.microservices.orderservice.entity.OrderEntity;
import com.spring.microservices.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class OrderCommandService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderCommandService(final OrderRepository orderRepository,
                               final KafkaTemplate<String, Object> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order createOrder(String productId, int quantity, String userId) {
        String orderId = java.util.UUID.randomUUID().toString();
        log.info("Generating orderId: {}", orderId);

        Order order = Order.of(orderId, productId, quantity, OrderStatus.ORDER_CREATED, userId);

        orderRepository.save(new OrderEntity());
        log.info("Order created successfully with orderId: {}", orderId);

        OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(orderId, productId, quantity, OrderStatus.ORDER_CREATED, UUID.fromString(userId));
        kafkaTemplate.send(KafkaTopics.ORDER_CREATED_EVENTS_TOPIC, orderCreatedEvent);
        log.info("Published OrderCreatedEvent to Kafka for orderId: {}", orderId);

        return order;
    }
}
