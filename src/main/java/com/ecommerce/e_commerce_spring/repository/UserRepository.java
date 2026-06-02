package com.ecommerce.e_commerce_spring.repository;

import com.ecommerce.e_commerce_spring.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {

}
