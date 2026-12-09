package com.insta.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Feed {
    private final List<ResultadoPublicacion> publicaciones = new ArrayList<>();

    public synchronized ResultadoPublicacion procesar(Publicable publicable) {
        ResultadoPublicacion resultado = publicable.publicar();
        for (int i = 0; i < publicaciones.size(); i++) {
            if (publicaciones.get(i).getIdPublicacion().equals(resultado.getIdPublicacion())) {
                publicaciones.set(i, resultado);
                return resultado;
            }
        }
        publicaciones.add(resultado);
        return resultado;
    }

    public synchronized List<ResultadoPublicacion> procesar(List<Publicable> listaPublicables) {
        List<ResultadoPublicacion> resultados = new ArrayList<>();
        for (Publicable publicable : listaPublicables) {
            resultados.add(procesar(publicable));
        }
        return resultados;
    }

    public synchronized void eliminar(Long idPublicacion) {
        publicaciones.removeIf(r -> r.getIdPublicacion().equals(idPublicacion));
    }

    public synchronized List<ResultadoPublicacion> obtenerTodas() {
        return Collections.unmodifiableList(new ArrayList<>(publicaciones));
    }

    public synchronized List<ResultadoPublicacion> obtenerVirales() {
        List<ResultadoPublicacion> virales = new ArrayList<>();
        for (ResultadoPublicacion r : publicaciones) {
            if (r.getEstado() == EstadoPublicacion.VIRAL) {
                virales.add(r);
            }
        }
        return virales;
    }

    public synchronized List<ResultadoPublicacion> generarRanking() {
        List<ResultadoPublicacion> copia = new ArrayList<>(publicaciones);
        copia.sort((r1, r2) -> {
            int cmp = Double.compare(r2.getRelevancia(), r1.getRelevancia());
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(publicaciones.indexOf(r1), publicaciones.indexOf(r2));
        });
        return copia;
    }
}