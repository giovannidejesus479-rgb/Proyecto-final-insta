package com.insta.dto;

import com.insta.model.EstadoPublicacion;
import com.insta.model.Publicacion;
import com.insta.model.ResultadoPublicacion;

import java.time.LocalDateTime;
import java.util.List;

public record PublicacionResponse(
        Long id,
        String autor,
        String titulo,
        String descripcion,
        double relevancia,
        EstadoPublicacion estado,
        int meGusta,
        int comentarios,
        int compartidos,
        boolean archivada,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaProcesamiento,
        List<ComentarioResponse> listaComentarios) {

    public static PublicacionResponse from(Publicacion publicacion, ResultadoPublicacion resultado) {
        List<ComentarioResponse> comentariosDTO = publicacion.getListaComentarios()
                .stream()
                .map(ComentarioResponse::from)
                .toList();

        return new PublicacionResponse(
                publicacion.getId(),
                resultado.getAutor(),
                publicacion.getTitulo(),
                resultado.getDescripcion(),
                resultado.getRelevancia(),
                resultado.getEstado(),
                publicacion.getMeGusta(),
                publicacion.getComentarios(),
                publicacion.getCompartidos(),
                publicacion.isArchivada(),
                publicacion.getFechaCreacion(),
                resultado.getFechaProcesamiento(),
                comentariosDTO
        );
    }
}
