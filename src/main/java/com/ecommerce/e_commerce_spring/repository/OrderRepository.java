package com.ecommerce.e_commerce_spring.repository;

import com.ecommerce.e_commerce_spring.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
