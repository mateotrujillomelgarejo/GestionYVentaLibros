package com.Libreria.Spring_server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Libreria.Spring_server.model.Cart;
import com.Libreria.Spring_server.service.CartService;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:4200")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('USER')")
    public Cart getCart(@PathVariable Long userId) {
        return cartService.getCartByUser(userId);
    }

    
    @PostMapping("/{userId}/add/{bookId}")
    @PreAuthorize("hasRole('USER')")
    public Cart addItem(@PathVariable Long userId,
                        @PathVariable Long bookId,
                        @RequestParam(defaultValue = "1") int quantity) {
        return cartService.addItem(userId, bookId, quantity);
    }

    
    @DeleteMapping("/{userId}/remove/{itemId}")
    @PreAuthorize("hasRole('USER')")
    public Cart removeItem(@PathVariable Long userId, @PathVariable Long itemId) {
        return cartService.removeItem(userId, itemId);
    }

    
    @DeleteMapping("/{userId}/clear")
    @PreAuthorize("hasRole('USER')")
    public void clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
    }
}
