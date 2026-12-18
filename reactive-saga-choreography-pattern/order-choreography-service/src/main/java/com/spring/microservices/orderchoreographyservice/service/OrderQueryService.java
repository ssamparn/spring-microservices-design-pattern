package com.spring.microservices.orderchoreographyservice.service;

import com.spring.microservices.orderchoreographyservice.entity.OrderEntity;
import com.spring.microservices.orderchoreographyservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderQueryService {

    @Autowired
    private OrderRepository purchaseOrderRepository;

    public List<OrderEntity> getAll() {
        return this.purchaseOrderRepository.findAll();
    }
}
