package com.Libreria.Spring_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Libreria.Spring_server.model.Editorial;

@Repository
public interface EditorialRepository extends JpaRepository<Editorial, Long> {
}
