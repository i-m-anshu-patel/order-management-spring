package com.anshu.order_management_spring.repository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public void save() {
        System.out.println("Order saved to database");
    }
}
