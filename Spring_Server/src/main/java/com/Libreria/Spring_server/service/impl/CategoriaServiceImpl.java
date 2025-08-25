package com.Libreria.Spring_server.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libreria.Spring_server.model.Categoria;
import com.Libreria.Spring_server.repository.CategoriaRepository;
import com.Libreria.Spring_server.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    @Override
    public Categoria create(Categoria categoria) {
        return repository.save(categoria);
    }

    @Override
    public Categoria update(Long id, Categoria categoria) {
        Categoria existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        existing.setNombre(categoria.getNombre());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Categoria> list() {
        return repository.findAll();
    }

    @Override
    public Categoria getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }
}
