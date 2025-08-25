package com.Libreria.Spring_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.Libreria.Spring_server.model.Book;
import com.Libreria.Spring_server.service.BookService;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:4200")
public class BookController {

    @Autowired
    private BookService bookService;

    
    @GetMapping
    public List<Book> list() {
        return bookService.list();
    }

    @GetMapping("/{id}")
    public Book byId(@PathVariable Long id) {
        return bookService.getById(id);
    }

    
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Book create(@RequestBody Book b) {
        return bookService.create(b);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book b) {
        return bookService.update(id, b);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }
}
