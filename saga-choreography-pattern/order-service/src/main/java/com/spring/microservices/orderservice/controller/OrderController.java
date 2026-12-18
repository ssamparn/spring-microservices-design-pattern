package com.spring.microservices.orderservice.controller;

import com.spring.microservices.common.model.order.Order;
import com.spring.microservices.orderservice.service.OrderCommandService;
import com.spring.microservices.orderservice.service.OrderQueryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderCommandService orderCommandService;

    @Autowired
    private OrderQueryService orderQueryService;

    @PostMapping("/create")
    public Order createOrder(@RequestParam String productId,
                             @RequestParam int quantity,
                             @RequestParam String userId) {
        log.info("Received order request for productId: {}, quantity: {}, userId: {}", productId, quantity, userId);
//        orderRequest.setOrderId(UUID.randomUUID());
        return this.orderCommandService.createOrder(productId, quantity, userId);
    }

    @GetMapping("/all")
    public List<Order> getOrders(){
        return this.orderQueryService.getAllOrders();
    }
}
