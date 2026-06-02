package com.ecommerce.e_commerce_spring.controller;


import com.ecommerce.e_commerce_spring.Entity.User;
import com.ecommerce.e_commerce_spring.repository.UserRepository;
import com.ecommerce.e_commerce_spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // POST - create category
    @PostMapping
    public ResponseEntity<String> saveUser(@RequestBody User user){
        User userSaved=userService.saveUser(user);
        return ResponseEntity.status(201).body("User created successful");
    }

    // GET - get all
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> user=userService.getAllUser();
        return ResponseEntity.ok(user);
    }

    // GET - get by id
    @GetMapping("{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id){
        Optional<User> user= userService.getUserById(id);

        if(user.isPresent()){
            return ResponseEntity.ok(user.get());
        }else{
            return ResponseEntity.status(404).body("User not found");
        }
    }

    // PUT - update category
    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){

        User userUpdated=userService.updateUser(user);
        return ResponseEntity.ok(userUpdated);
    }

    // DELETE - delete by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        userService.deleteUser(id);

        return ResponseEntity.ok("User deleted successfully");


    }

}
