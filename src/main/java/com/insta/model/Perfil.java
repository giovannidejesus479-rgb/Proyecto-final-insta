package com.insta.model;

import java.time.LocalDateTime;

public class Perfil {
    private final String username;
    private String nombre;
    private String biografia;
    private final LocalDateTime fechaCreacion;

    public Perfil(String username, String nombre, String biografia) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del perfil es obligatorio");
        }
        this.username = username.trim();
        this.nombre = nombre.trim();
        this.biografia = biografia != null ? biografia.trim() : "";
        this.fechaCreacion = LocalDateTime.now();
    }

    public void actualizar(String nombre, String biografia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del perfil no puede estar vacío");
        }
        this.nombre = nombre.trim();
        this.biografia = biografia != null ? biografia.trim() : "";
    }

    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }

    public String getBiografia() {
        return biografia;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
}