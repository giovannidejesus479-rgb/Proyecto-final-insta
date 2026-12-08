package com.insta.model;

import java.time.LocalDateTime;

public class Comentario {
    private final Long id;
    private final String autor;
    private final String texto;
    private final LocalDateTime fechaCreacion;

    public Comentario(Long id, String autor, String texto) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor del comentario es obligatorio");
        }
        if (texto == null || texto.isBlank() || texto.length() > 200) {
            throw new IllegalArgumentException("El comentario debe tener entre 1 y 200 caracteres");
        }
        this.id = id;
        this.autor = autor.trim();
        this.texto = texto.trim();
        this.fechaCreacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getAutor() {
        return autor;
    }

    public String getTexto() {
        return texto;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
}