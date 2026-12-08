package com.insta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ComentarioRequest {

    private String autor;

    @NotBlank(message = "El texto del comentario es obligatorio")
    @Size(max = 200, message = "El comentario no puede superar 200 caracteres")
    private String texto;

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
