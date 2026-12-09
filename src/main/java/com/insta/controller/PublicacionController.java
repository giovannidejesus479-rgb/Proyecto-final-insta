package com.insta.controller;

import com.insta.dto.ComentarioRequest;
import com.insta.dto.CrearPublicacionRequest;
import com.insta.dto.PublicacionResponse;
import com.insta.service.FeedService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/publicaciones")
public class PublicacionController {

    private final FeedService feedService;

    public PublicacionController(FeedService feedService) {
        this.feedService = feedService;
    }

    @PostMapping
    public ResponseEntity<PublicacionResponse> crear(@Valid @RequestBody CrearPublicacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(feedService.crearPublicacion(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicacionResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.obtenerDetalle(id));
    }

    @GetMapping("/archivadas")
    public ResponseEntity<List<PublicacionResponse>> obtenerArchivadas() {
        return ResponseEntity.ok(feedService.obtenerArchivadas());
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<PublicacionResponse> darMeGusta(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.darMeGusta(id));
    }

    @DeleteMapping("/{id}/like")
    public ResponseEntity<PublicacionResponse> quitarMeGusta(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.quitarMeGusta(id));
    }

    @PostMapping("/{id}/comentarios")
    public ResponseEntity<PublicacionResponse> comentar(
            @PathVariable Long id,
            @Valid @RequestBody ComentarioRequest request) {
        return ResponseEntity.ok(feedService.agregarComentario(id, request));
    }

    @PostMapping("/{id}/compartir")
    public ResponseEntity<PublicacionResponse> compartir(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.compartir(id));
    }

    @PostMapping("/{id}/visualizacion")
    public ResponseEntity<PublicacionResponse> registrarVisualizacion(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.registrarVisualizacion(id));
    }

    @PatchMapping("/{id}/archivar")
    public ResponseEntity<PublicacionResponse> archivar(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.archivar(id));
    }

    @PatchMapping("/{id}/desarchivar")
    public ResponseEntity<PublicacionResponse> desarchivar(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.desarchivar(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        feedService.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Publicación " + id + " eliminada correctamente"));
    }
}