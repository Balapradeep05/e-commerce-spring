package com.ecommerce.e_commerce_spring.service;

import com.ecommerce.e_commerce_spring.Entity.User;
import com.ecommerce.e_commerce_spring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public User saveUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Integer id){
        return userRepository.findById(id);
    }

    public User updateUser(User user){
        return userRepository.save(user);
    }

    public void deleteUser( int user){

        userRepository.deleteById(user);
    }
}
