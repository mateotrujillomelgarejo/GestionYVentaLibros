package com.Libreria.Spring_server.service;

import java.util.List;

import com.Libreria.Spring_server.model.Book;

public interface BookService {
    Book create(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
    List<Book> list();
    Book getById(Long id);
}
