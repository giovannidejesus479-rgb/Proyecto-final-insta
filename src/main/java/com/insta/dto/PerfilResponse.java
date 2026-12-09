package com.insta.dto;

import com.insta.model.Perfil;

import java.time.LocalDateTime;

public record PerfilResponse(
        String username,
        String nombre,
        String biografia,
        LocalDateTime fechaCreacion) {

    public static PerfilResponse from(Perfil perfil) {
        return new PerfilResponse(
                perfil.getUsername(),
                perfil.getNombre(),
                perfil.getBiografia(),
                perfil.getFechaCreacion()
        );
    }
}
