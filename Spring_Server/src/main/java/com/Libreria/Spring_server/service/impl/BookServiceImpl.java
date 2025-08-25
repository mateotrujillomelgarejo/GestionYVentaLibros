package com.Libreria.Spring_server.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libreria.Spring_server.model.Book;
import com.Libreria.Spring_server.repository.BookRepository;
import com.Libreria.Spring_server.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository repository;

    @Override
    public Book create(Book book) {
        return repository.save(book);
    }

    @Override
    public Book update(Long id, Book book) {
        Book existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        existing.setTitulo(book.getTitulo());
        existing.setAutor(book.getAutor());
        existing.setPrecio(book.getPrecio());
        existing.setStock(book.getStock());
        existing.setDescripcion(book.getDescripcion());
        existing.setEstado(book.getEstado());
        existing.setId_editorial(book.getId_editorial());
        existing.setId_categoria(book.getId_categoria());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Book> list() {
        return repository.findAll();
    }

    @Override
    public Book getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }
}
