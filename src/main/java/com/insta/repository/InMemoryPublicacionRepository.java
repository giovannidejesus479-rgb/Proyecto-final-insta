package com.insta.repository;

import com.insta.model.Publicacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryPublicacionRepository implements PublicacionRepository {

    private final ConcurrentHashMap<Long, Publicacion> almacenamiento = new ConcurrentHashMap<>();
    private final AtomicLong secuenciaPublicaciones = new AtomicLong(1);
    private final AtomicLong secuenciaComentarios = new AtomicLong(1);

    @Override
    public Long generarId() {
        return secuenciaPublicaciones.getAndIncrement();
    }

    @Override
    public Long generarComentarioId() {
        return secuenciaComentarios.getAndIncrement();
    }

    @Override
    public Publicacion guardar(Publicacion publicacion) {
        almacenamiento.put(publicacion.getId(), publicacion);
        return publicacion;
    }

    @Override
    public Optional<Publicacion> buscarPorId(Long id) {
        return Optional.ofNullable(almacenamiento.get(id));
    }

    @Override
    public List<Publicacion> buscarTodas() {
        return new ArrayList<>(almacenamiento.values());
    }

    @Override
    public boolean eliminarPorId(Long id) {
        return almacenamiento.remove(id) != null;
    }

    @Override
    public boolean existePorId(Long id) {
        return almacenamiento.containsKey(id);
    }
}
