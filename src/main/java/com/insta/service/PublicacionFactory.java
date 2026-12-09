package com.insta.service;

import com.insta.dto.CrearPublicacionRequest;
import com.insta.exception.BusinessException;
import com.insta.model.FormatoImagen;
import com.insta.model.Publicacion;
import com.insta.model.PublicacionImagen;
import com.insta.model.PublicacionTexto;
import com.insta.model.PublicacionVideo;
import org.springframework.stereotype.Component;

@Component
public class PublicacionFactory {

    public Publicacion crear(Long id, String autor, CrearPublicacionRequest request) {
        String tipo = request.getTipo().trim().toUpperCase();
        String titulo = request.getTitulo().trim();

        return switch (tipo) {
            case "TEXTO" -> new PublicacionTexto(
                    id,
                    autor,
                    titulo,
                    request.getMeGusta(),
                    request.getComentarios(),
                    request.getCompartidos(),
                    request.getTexto()
            );
            case "IMAGEN" -> {
                FormatoImagen formato = parseFormato(request.getFormato());
                yield new PublicacionImagen(
                        id,
                        autor,
                        titulo,
                        request.getMeGusta(),
                        request.getComentarios(),
                        request.getCompartidos(),
                        request.getDescripcionImagen(),
                        formato
                );
            }
            case "VIDEO" -> {
                int duracion = request.getDuracionSegundos() != null ? request.getDuracionSegundos() : 0;
                yield new PublicacionVideo(
                        id,
                        autor,
                        titulo,
                        request.getMeGusta(),
                        request.getComentarios(),
                        request.getCompartidos(),
                        duracion,
                        request.getVisualizaciones()
                );
            }
            default -> throw new BusinessException(
                    "TIPO_INVALIDO",
                    "Tipo de publicación no válido: '" + request.getTipo() + "'. Valores permitidos: TEXTO, IMAGEN, VIDEO"
            );
        };
    }

    private FormatoImagen parseFormato(String formatoTexto) {
        if (formatoTexto == null || formatoTexto.isBlank()) {
            return null;
        }
        try {
            return FormatoImagen.valueOf(formatoTexto.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(
                    "FORMATO_INVALIDO",
                    "Formato de imagen no válido: '" + formatoTexto + "'. Valores permitidos: JPG, PNG, WEBP"
            );
        }
    }
}
