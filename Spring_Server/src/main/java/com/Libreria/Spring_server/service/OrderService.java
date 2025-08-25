package com.Libreria.Spring_server.service;

import java.util.List;

import com.Libreria.Spring_server.model.Order;

public interface OrderService {
    Order createOrder(Long userId);
    List<Order> listOrdersByUser(Long userId);
    Order getById(Long orderId);
}
