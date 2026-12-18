package com.spring.microservices.orderservice.service;

import com.spring.microservices.common.model.order.Order;
import com.spring.microservices.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderQueryService {

    private final OrderRepository orderRepository;

    public OrderQueryService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll()
                .map(orderEntity -> new Order(
                        orderEntity.getOrderId(),
                        orderEntity.getProductId(),
                        orderEntity.getQuantity(),
                        orderEntity.getOrderStatus(),
                        orderEntity.getUserId()
                ));
    }
}
