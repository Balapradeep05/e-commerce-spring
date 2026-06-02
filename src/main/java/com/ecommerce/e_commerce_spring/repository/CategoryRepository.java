package com.ecommerce.e_commerce_spring.repository;

import com.ecommerce.e_commerce_spring.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
}
