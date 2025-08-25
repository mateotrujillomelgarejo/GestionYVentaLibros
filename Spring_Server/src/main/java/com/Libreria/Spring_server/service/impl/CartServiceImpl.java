package com.Libreria.Spring_server.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libreria.Spring_server.model.Book;
import com.Libreria.Spring_server.model.Cart;
import com.Libreria.Spring_server.model.CartItem;
import com.Libreria.Spring_server.repository.BookRepository;
import com.Libreria.Spring_server.repository.CartItemRepository;
import com.Libreria.Spring_server.repository.CartRepository;
import com.Libreria.Spring_server.repository.UserRepository;
import com.Libreria.Spring_server.service.CartService;

@Service
public class CartServiceImpl implements CartService {

    @Autowired private CartRepository cartRepo;
    @Autowired private CartItemRepository itemRepo;
    @Autowired private BookRepository bookRepo;
    @Autowired private UserRepository userRepo;

    @Override
    public Cart getCartByUser(Long userId) {
        return cartRepo.findByUserId(userId)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUser(userRepo.findById(userId)
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado")));
                    return cartRepo.save(cart);
                });
    }

    @Override
    public Cart addItem(Long userId, Long bookId, int quantity) {
        Cart cart = getCartByUser(userId);
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setBook(book);
        item.setQuantity(quantity);
        itemRepo.save(item);

        cart.getItems().add(item);
        return cartRepo.save(cart);
    }

    @Override
    public Cart removeItem(Long userId, Long itemId) {
        Cart cart = getCartByUser(userId);
        CartItem item = itemRepo.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new RuntimeException("El item no pertenece al carrito del usuario");
        }

        cart.getItems().remove(item);
        itemRepo.delete(item);
        return cartRepo.save(cart);
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = getCartByUser(userId);
        itemRepo.deleteAll(cart.getItems());
        cart.getItems().clear();
        cartRepo.save(cart);
    }
}
