package com.ecommerce.e_commerce_spring.repository;

import com.ecommerce.e_commerce_spring.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRespository extends JpaRepository<Product,Integer> {
}
