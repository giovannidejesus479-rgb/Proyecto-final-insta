package com.insta.service;

import com.insta.dto.ComentarioRequest;
import com.insta.dto.CrearPublicacionRequest;
import com.insta.dto.PublicacionResponse;
import com.insta.exception.BusinessException;
import com.insta.exception.ResourceNotFoundException;
import com.insta.model.Comentario;
import com.insta.model.EstadoPublicacion;
import com.insta.model.Feed;
import com.insta.model.Publicacion;
import com.insta.model.ResultadoPublicacion;
import com.insta.repository.PerfilRepository;
import com.insta.repository.PublicacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {

    private final PublicacionRepository publicacionRepository;
    private final PerfilRepository perfilRepository;
    private final Feed feed;
    private final PublicacionFactory publicacionFactory;

    public FeedService(
            PublicacionRepository publicacionRepository,
            PerfilRepository perfilRepository,
            Feed feed,
            PublicacionFactory publicacionFactory) {
        this.publicacionRepository = publicacionRepository;
        this.perfilRepository = perfilRepository;
        this.feed = feed;
        this.publicacionFactory = publicacionFactory;
    }

    public PublicacionResponse crearPublicacion(CrearPublicacionRequest request) {
        Long id = publicacionRepository.generarId();
        String autor = perfilRepository.obtenerPerfil().getUsername();

        Publicacion publicacion = publicacionFactory.crear(id, autor, request);
        publicacionRepository.guardar(publicacion);
        ResultadoPublicacion resultado = feed.procesar(publicacion);

        return PublicacionResponse.from(publicacion, resultado);
    }

    public PublicacionResponse obtenerDetalle(Long id) {
        Publicacion publicacion = buscarPublicacionOError(id);
        ResultadoPublicacion resultado = publicacion.publicar();
        return PublicacionResponse.from(publicacion, resultado);
    }

    public List<ResultadoPublicacion> obtenerFeed() {
        return feed.obtenerTodas();
    }

    public List<ResultadoPublicacion> obtenerRanking() {
        return feed.generarRanking();
    }

    public List<ResultadoPublicacion> obtenerVirales() {
        return feed.obtenerVirales();
    }

    public List<PublicacionResponse> obtenerArchivadas() {
        return publicacionRepository.buscarTodas().stream()
                .filter(Publicacion::isArchivada)
                .map(pub -> PublicacionResponse.from(pub, pub.publicar()))
                .toList();
    }

    public PublicacionResponse darMeGusta(Long id) {
        Publicacion publicacion = buscarActivaParaInteraccion(id);
        publicacion.darMeGusta();
        return actualizarYResponder(publicacion);
    }

    public PublicacionResponse quitarMeGusta(Long id) {
        Publicacion publicacion = buscarActivaParaInteraccion(id);
        publicacion.quitarMeGusta();
        return actualizarYResponder(publicacion);
    }

    public PublicacionResponse agregarComentario(Long id, ComentarioRequest request) {
        Publicacion publicacion = buscarActivaParaInteraccion(id);
        String autor = (request.getAutor() != null && !request.getAutor().isBlank())
                ? request.getAutor()
                : perfilRepository.obtenerPerfil().getUsername();

        Comentario comentario = new Comentario(
                publicacionRepository.generarComentarioId(),
                autor,
                request.getTexto()
        );
        publicacion.agregarComentario(comentario);
        return actualizarYResponder(publicacion);
    }

    public PublicacionResponse compartir(Long id) {
        Publicacion publicacion = buscarActivaParaInteraccion(id);
        publicacion.compartir();
        return actualizarYResponder(publicacion);
    }

    public PublicacionResponse registrarVisualizacion(Long id) {
        Publicacion publicacion = buscarActivaParaInteraccion(id);
        publicacion.registrarVisualizacion();
        return actualizarYResponder(publicacion);
    }

    public PublicacionResponse archivar(Long id) {
        Publicacion publicacion = buscarPublicacionOError(id);
        publicacion.archivar();
        publicacionRepository.guardar(publicacion);
        feed.eliminar(id);
        return PublicacionResponse.from(publicacion, publicacion.publicar());
    }

    public PublicacionResponse desarchivar(Long id) {
        Publicacion publicacion = buscarPublicacionOError(id);
        publicacion.desarchivar();
        publicacionRepository.guardar(publicacion);
        ResultadoPublicacion resultado = feed.procesar(publicacion);
        return PublicacionResponse.from(publicacion, resultado);
    }

    public void eliminar(Long id) {
        if (!publicacionRepository.eliminarPorId(id)) {
            throw new ResourceNotFoundException(
                    "PUBLICACION_NO_ENCONTRADA",
                    "No existe una publicación con id " + id
            );
        }
        feed.eliminar(id);
    }

    private Publicacion buscarPublicacionOError(Long id) {
        return publicacionRepository.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "PUBLICACION_NO_ENCONTRADA",
                        "No existe una publicación con id " + id
                ));
    }

    private Publicacion buscarActivaParaInteraccion(Long id) {
        Publicacion publicacion = buscarPublicacionOError(id);
        if (publicacion.publicar().getEstado() == EstadoPublicacion.RECHAZADA) {
            throw new BusinessException(
                    "PUBLICACION_RECHAZADA",
                    "No se permite interactuar con una publicación en estado RECHAZADA"
            );
        }
        return publicacion;
    }

    private PublicacionResponse actualizarYResponder(Publicacion publicacion) {
        publicacionRepository.guardar(publicacion);
        ResultadoPublicacion resultado = publicacion.isArchivada()
                ? publicacion.publicar()
                : feed.procesar(publicacion);
        return PublicacionResponse.from(publicacion, resultado);
    }
}