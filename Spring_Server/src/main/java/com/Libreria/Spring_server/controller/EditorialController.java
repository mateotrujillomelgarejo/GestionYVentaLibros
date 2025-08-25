package com.Libreria.Spring_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.Libreria.Spring_server.model.Editorial;
import com.Libreria.Spring_server.service.EditorialService;

@RestController
@RequestMapping("/api/editoriales")
@CrossOrigin(origins = "http://localhost:4200")
public class EditorialController {

    @Autowired
    private EditorialService editorialService;

    @GetMapping
    public List<Editorial> list() {
        return editorialService.list();
    }

    @GetMapping("/{id}")
    public Editorial byId(@PathVariable Long id) {
        return editorialService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Editorial create(@RequestBody Editorial editorial) {
        return editorialService.create(editorial);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Editorial update(@PathVariable Long id, @RequestBody Editorial editorial) {
        return editorialService.update(id, editorial);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        editorialService.delete(id);
    }
}
