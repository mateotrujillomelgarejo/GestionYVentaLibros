package com.Libreria.Spring_server.service;

import java.util.List;

import com.Libreria.Spring_server.model.Categoria;

public interface CategoriaService {
    Categoria create(Categoria categoria);
    Categoria update(Long id, Categoria categoria);
    void delete(Long id);
    List<Categoria> list();
    Categoria getById(Long id);
}
