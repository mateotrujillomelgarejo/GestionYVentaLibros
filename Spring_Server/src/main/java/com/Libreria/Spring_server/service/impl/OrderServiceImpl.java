package com.Libreria.Spring_server.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libreria.Spring_server.model.Cart;
import com.Libreria.Spring_server.model.CartItem;
import com.Libreria.Spring_server.model.Order;
import com.Libreria.Spring_server.model.OrderItem;
import com.Libreria.Spring_server.repository.OrderRepository;
import com.Libreria.Spring_server.repository.UserRepository;
import com.Libreria.Spring_server.service.CartService;
import com.Libreria.Spring_server.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired private OrderRepository orderRepo;
    @Autowired private CartService cartService;
    @Autowired private UserRepository userRepo;

    @Override
    public Order createOrder(Long userId) {
        Cart cart = cartService.getCartByUser(userId);
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        Order order = new Order();
        order.setUser(userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado")));
        order.setCreatedAt(LocalDateTime.now());

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem ci : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setTitulo(ci.getBook().getTitulo());
            oi.setPrecio(ci.getBook().getPrecio());
            oi.setQuantity(ci.getQuantity());
            orderItems.add(oi);
            total += oi.getSubtotal();
        }

        order.setItems(orderItems);
        order.setTotal(total);

        Order saved = orderRepo.save(order);

        cartService.clearCart(userId);

        return saved;
    }

    @Override
    public List<Order> listOrdersByUser(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    @Override
    public Order getById(Long orderId) {
        return orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }
}
