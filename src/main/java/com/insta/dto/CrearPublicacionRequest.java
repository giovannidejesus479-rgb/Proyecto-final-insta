package com.insta.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CrearPublicacionRequest {

    @NotBlank(message = "El campo tipo es obligatorio (TEXTO, IMAGEN o VIDEO)")
    private String tipo;

    @NotBlank(message = "El campo titulo es obligatorio")
    private String titulo;

    @Min(value = 0, message = "meGusta no puede ser negativo")
    private int meGusta;

    @Min(value = 0, message = "comentarios no puede ser negativo")
    private int comentarios;

    @Min(value = 0, message = "compartidos no puede ser negativo")
    private int compartidos;

    // Específico de TEXTO
    private String texto;

    // Específico de IMAGEN
    private String descripcionImagen;
    private String formato;

    // Específico de VIDEO
    private Integer duracionSegundos;

    @Min(value = 0, message = "visualizaciones no puede ser negativo")
    private int visualizaciones;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getMeGusta() {
        return meGusta;
    }

    public void setMeGusta(int meGusta) {
        this.meGusta = meGusta;
    }

    public int getComentarios() {
        return comentarios;
    }

    public void setComentarios(int comentarios) {
        this.comentarios = comentarios;
    }

    public int getCompartidos() {
        return compartidos;
    }

    public void setCompartidos(int compartidos) {
        this.compartidos = compartidos;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getDescripcionImagen() {
        return descripcionImagen;
    }

    public void setDescripcionImagen(String descripcionImagen) {
        this.descripcionImagen = descripcionImagen;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Integer getDuracionSegundos() {
        return duracionSegundos;
    }

    public void setDuracionSegundos(Integer duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    public int getVisualizaciones() {
        return visualizaciones;
    }

    public void setVisualizaciones(int visualizaciones) {
        this.visualizaciones = visualizaciones;
    }
}
