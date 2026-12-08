package com.insta.model;

public final class PublicacionTexto extends Publicacion {
    private final String texto;

    public PublicacionTexto(
            Long id,
            String autor,
            String titulo,
            int meGusta,
            int comentarios,
            int compartidos,
            String texto) {
        super(id, autor, titulo, meGusta, comentarios, compartidos);
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    @Override
    protected boolean validarContenido() {
        if (texto == null) {
            return false;
        }
        int len = texto.length();
        return len >= 10 && len <= 280;
    }

    @Override
    protected double calcularRelevancia() {
        return meGusta + (comentarios * 3.0) + (compartidos * 5.0);
    }

    @Override
    protected String getDescripcion() {
        return "Texto | " + titulo + " | " + autor;
    }
}