package com.Libreria.Spring_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Libreria.Spring_server.model.Order;
import com.Libreria.Spring_server.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/{userId}/create")
    @PreAuthorize("hasRole('USER')")
    public Order createOrder(@PathVariable Long userId) {
        return orderService.createOrder(userId);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('USER')")
    public List<Order> listOrdersByUser(@PathVariable Long userId) {
        return orderService.listOrdersByUser(userId);
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasRole('USER')")
    public Order getById(@PathVariable Long orderId) {
        return orderService.getById(orderId);
    }
}
