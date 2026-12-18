package com.spring.microservices.orderchoreographyservice.config;

import com.spring.microservices.orderchoreographyservice.entity.OrderEntity;
import com.spring.microservices.orderchoreographyservice.repository.OrderRepository;
import com.spring.microservices.orderchoreographyservice.service.OrderStatusPublisher;
import com.spring.microservices.choreography.events.inventory.InventoryStatus;
import com.spring.microservices.choreography.events.order.OrderStatus;
import com.spring.microservices.choreography.events.payment.PaymentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

@Service
public class OrderStatusUpdateEventHandler {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderStatusPublisher orderStatusPublisher;

    @Transactional
    public void updateOrder(final UUID orderId, Consumer<OrderEntity> consumer) {
        this.orderRepository
                .findById(orderId)
                .ifPresent(consumer.andThen(this::updateOrder));
    }

    private void updateOrder(OrderEntity orderEntity) {
        if (Objects.isNull(orderEntity.getInventoryStatus()) || Objects.isNull(orderEntity.getPaymentStatus()))
            return;
        boolean isComplete = PaymentStatus.RESERVED == orderEntity.getPaymentStatus() && InventoryStatus.RESERVED == orderEntity.getInventoryStatus();
        OrderStatus orderStatus = isComplete ? OrderStatus.ORDER_COMPLETED : OrderStatus.ORDER_CANCELLED;
        orderEntity.setOrderStatus(orderStatus);
        if (!isComplete){
            this.orderStatusPublisher.raiseOrderEvent(orderEntity, orderStatus);
        }
    }
}
