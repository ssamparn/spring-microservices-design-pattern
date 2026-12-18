package com.spring.microservices.orderchoreographyservice.service;

import com.spring.microservices.orderchoreographyservice.entity.OrderEntity;
import com.spring.microservices.orderchoreographyservice.repository.OrderRepository;
import com.spring.microservices.choreography.dto.OrderRequestDto;
import com.spring.microservices.choreography.events.order.OrderStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderCommandService {

    @Autowired
    private Map<Integer, Integer> productPriceMap;

    @Autowired
    private OrderRepository purchaseOrderRepository;

    @Autowired
    private OrderStatusPublisher publisher;

    public OrderEntity createOrder(OrderRequestDto orderRequest) {
        OrderEntity purchaseOrderEntity = this.dtoToEntity(orderRequest);
        OrderEntity persistedOrderEntity = this.purchaseOrderRepository.save(purchaseOrderEntity);

        this.publisher.raiseOrderEvent(persistedOrderEntity, OrderStatus.ORDER_CREATED);

        return persistedOrderEntity;
    }

    private OrderEntity dtoToEntity(OrderRequestDto orderRequest) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setId(orderRequest.getOrderId());
        orderEntity.setProductId(orderRequest.getProductId());
        orderEntity.setUserId(orderRequest.getUserId());
        orderEntity.setOrderStatus(OrderStatus.ORDER_CREATED);
        orderEntity.setPrice(productPriceMap.get(orderRequest.getProductId()));

        return orderEntity;
    }
}
