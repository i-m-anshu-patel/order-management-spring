package com.anshu.order_management_spring.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MongoOrderRepository implements OrderRepository {
    
    @Override
    public void save() {
        System.out.println("Saving ordder in MongoDB");
    }
}
