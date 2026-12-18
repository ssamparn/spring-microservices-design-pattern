package com.spring.microservices.orderchoreographyservice.service;

import com.spring.microservices.orderchoreographyservice.entity.OrderEntity;
import com.spring.microservices.choreography.dto.PurchaseOrderDto;
import com.spring.microservices.choreography.events.order.OrderEvent;
import com.spring.microservices.choreography.events.order.OrderStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Sinks;

@Service
public class OrderStatusPublisher {

    @Autowired
    private Sinks.Many<OrderEvent> orderEventSink;

    public void raiseOrderEvent(final OrderEntity orderEntity, OrderStatus orderStatus) {
        PurchaseOrderDto purchaseOrderDto = PurchaseOrderDto.of(
                orderEntity.getId(),
                orderEntity.getProductId(),
                orderEntity.getPrice(),
                orderEntity.getUserId()
        );
        OrderEvent orderEvent = new OrderEvent(purchaseOrderDto, orderStatus);
        orderEventSink.tryEmitNext(orderEvent);
    }
}
