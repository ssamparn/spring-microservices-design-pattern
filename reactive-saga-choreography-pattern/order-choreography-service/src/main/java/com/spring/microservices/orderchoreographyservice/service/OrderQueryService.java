package com.spring.microservices.orderchoreographyservice.service;

import com.spring.microservices.orderchoreographyservice.entity.PurchaseOrder;
import com.spring.microservices.orderchoreographyservice.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderQueryService {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    public List<PurchaseOrder> getAll() {
        return this.purchaseOrderRepository.findAll();
    }
}
