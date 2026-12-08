package com.insta.service;

import com.insta.dto.ActualizarPerfilRequest;
import com.insta.dto.PerfilResponse;
import com.insta.model.Perfil;
import com.insta.repository.PerfilRepository;
import org.springframework.stereotype.Service;

@Service
public class PerfilService {

    private final PerfilRepository perfilRepository;

    public PerfilService(PerfilRepository perfilRepository) {
        this.perfilRepository = perfilRepository;
    }

    public PerfilResponse obtenerPerfil() {
        return PerfilResponse.from(perfilRepository.obtenerPerfil());
    }

    public PerfilResponse actualizarPerfil(ActualizarPerfilRequest request) {
        Perfil perfil = perfilRepository.obtenerPerfil();
        perfil.actualizar(request.getNombre(), request.getBiografia());
        perfilRepository.guardar(perfil);
        return PerfilResponse.from(perfil);
    }
}