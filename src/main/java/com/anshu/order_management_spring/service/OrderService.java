package com.anshu.order_management_spring.service;

import org.springframework.stereotype.Service;

import com.anshu.order_management_spring.repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void createOrder() {
        orderRepository.save();
        System.out.println("Order created successfully");
    }
}
