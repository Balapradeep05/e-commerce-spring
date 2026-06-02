package com.ecommerce.e_commerce_spring.controller;

import com.ecommerce.e_commerce_spring.Entity.Order;
import com.ecommerce.e_commerce_spring.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // POST - create order
    @PostMapping
    public ResponseEntity<Order> saveOrder(@RequestBody Order order) {
        Order saved = orderService.saveOrder(order);
        return ResponseEntity.status(201).body(saved);
    }

    // GET - get all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.findAllOrders();
        return ResponseEntity.ok(orders);
    }

    // GET - get by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        Optional<Order> order = orderService.getOrderById(id);
        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        } else {
            return ResponseEntity.status(404).body("Order not found");
        }
    }

    // PUT - update order
    @PutMapping
    public ResponseEntity<Order> updateOrder(@RequestBody Order order) {
        Order updated = orderService.updateOrder(order);
        return ResponseEntity.ok(updated);
    }

    // DELETE - delete by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderById(@PathVariable int id) {
        orderService.deleteOrderById(id);
        return ResponseEntity.ok("Order deleted successfully");
    }
}
