package com.insta.dto;

import com.insta.model.Comentario;

import java.time.LocalDateTime;

public record ComentarioResponse(
        Long id,
        String autor,
        String texto,
        LocalDateTime fechaCreacion) {

    public static ComentarioResponse from(Comentario comentario) {
        return new ComentarioResponse(
                comentario.getId(),
                comentario.getAutor(),
                comentario.getTexto(),
                comentario.getFechaCreacion()
        );
    }
}
