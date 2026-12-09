package com.insta.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public sealed abstract class Publicacion implements Publicable
        permits PublicacionTexto, PublicacionImagen, PublicacionVideo {

    protected final Long id;
    protected final String autor;
    protected final String titulo;
    protected final LocalDateTime fechaCreacion;
    protected int meGusta;
    protected int comentarios;
    protected int compartidos;
    private boolean archivada;
    private final List<Comentario> listaComentarios = new ArrayList<>();

    protected Publicacion(
            Long id,
            String autor,
            String titulo,
            int meGusta,
            int comentarios,
            int compartidos) {
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.fechaCreacion = LocalDateTime.now();
        this.meGusta = meGusta;
        this.comentarios = comentarios;
        this.compartidos = compartidos;
        this.archivada = false;
    }

    protected abstract boolean validarContenido();
    protected abstract double calcularRelevancia();
    protected abstract String getDescripcion();

    private boolean validarDatosGenerales() {
        return id != null
                && autor != null && !autor.isBlank()
                && titulo != null && !titulo.isBlank()
                && meGusta >= 0
                && comentarios >= 0
                && compartidos >= 0;
    }

    @Override
    public final ResultadoPublicacion publicar() {
        boolean valido = validarDatosGenerales() && validarContenido();
        EstadoPublicacion estado;
        double relevancia = 0.0;

        if (!valido) {
            estado = EstadoPublicacion.RECHAZADA;
        } else {
            relevancia = calcularRelevancia();
            if (relevancia < 100) {
                estado = EstadoPublicacion.PUBLICADA;
            } else if (relevancia < 300) {
                estado = EstadoPublicacion.DESTACADA;
            } else {
                estado = EstadoPublicacion.VIRAL;
            }
        }

        return new ResultadoPublicacion(id, autor, getDescripcion(), relevancia, estado);
    }

    public void darMeGusta() {
        this.meGusta++;
    }

    public void quitarMeGusta() {
        if (this.meGusta > 0) {
            this.meGusta--;
        }
    }

    public void agregarComentario(Comentario comentario) {
        if (comentario == null) {
            throw new IllegalArgumentException("El comentario no puede ser nulo");
        }
        this.listaComentarios.add(comentario);
        this.comentarios++;
    }

    public void compartir() {
        this.compartidos++;
    }

    public void registrarVisualizacion() {
        throw new UnsupportedOperationException(
                "Solo las publicaciones de video permiten registrar visualizaciones");
    }

    public void archivar() {
        this.archivada = true;
    }

    public void desarchivar() {
        this.archivada = false;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public int getMeGusta() {
        return meGusta;
    }

    public int getComentarios() {
        return comentarios;
    }

    public int getCompartidos() {
        return compartidos;
    }

    public boolean isArchivada() {
        return archivada;
    }

    public List<Comentario> getListaComentarios() {
        return Collections.unmodifiableList(listaComentarios);
    }
}