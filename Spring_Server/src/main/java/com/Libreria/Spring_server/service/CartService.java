package com.Libreria.Spring_server.service;

import com.Libreria.Spring_server.model.Cart;

public interface CartService {
    Cart getCartByUser(Long userId);
    Cart addItem(Long userId, Long bookId, int quantity);
    Cart removeItem(Long userId, Long itemId);
    void clearCart(Long userId);
}
