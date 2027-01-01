package com.anshu.order_management_spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.anshu.order_management_spring.service.OrderService;

@RestController
public class HelloController {
    
    private final OrderService orderService;

    public HelloController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/api/hello")
    public String sayHello() {
        orderService.createOrder();
        return "Spring Dependency Injection is working!";
    }
}
