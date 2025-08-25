package com.Libreria.Spring_server.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libreria.Spring_server.model.Editorial;
import com.Libreria.Spring_server.repository.EditorialRepository;
import com.Libreria.Spring_server.service.EditorialService;

@Service
public class EditorialServiceImpl implements EditorialService {

    @Autowired
    private EditorialRepository repository;

    @Override
    public Editorial create(Editorial editorial) {
        return repository.save(editorial);
    }

    @Override
    public Editorial update(Long id, Editorial editorial) {
        Editorial existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editorial no encontrada"));
        existing.setNombre(editorial.getNombre());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Editorial> list() {
        return repository.findAll();
    }

    @Override
    public Editorial getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Editorial no encontrada"));
    }
}
