package com.insta.repository;

import com.insta.model.Publicacion;

import java.util.List;
import java.util.Optional;

public interface PublicacionRepository {
    Long generarId();
    Long generarComentarioId();
    Publicacion guardar(Publicacion publicacion);
    Optional<Publicacion> buscarPorId(Long id);
    List<Publicacion> buscarTodas();
    boolean eliminarPorId(Long id);
    boolean existePorId(Long id);
}
