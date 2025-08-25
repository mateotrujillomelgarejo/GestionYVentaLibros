package com.Libreria.Spring_server.service;

import java.util.List;

import com.Libreria.Spring_server.model.Editorial;

public interface EditorialService {
    Editorial create(Editorial editorial);
    Editorial update(Long id, Editorial editorial);
    void delete(Long id);
    List<Editorial> list();
    Editorial getById(Long id);
}
