package com.Libreria.Spring_server.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "libro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_libro;

    private String titulo;
    private String autor;
    private Double precio;
    private Integer stock;
    private String descripcion;
    private String estado;

    private String imagenUrl;

    @ManyToOne
    @JoinColumn(name = "editorial_id")
    private Editorial id_editorial;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria id_categoria;
}

