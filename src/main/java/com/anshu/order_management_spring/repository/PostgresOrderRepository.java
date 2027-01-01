package com.anshu.order_management_spring.repository;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

@Repository
@Primary
public class PostgresOrderRepository implements OrderRepository{
    
    @Override
    public void save() {
        System.out.println("Saving order in PostgreSQL");
    }
}
