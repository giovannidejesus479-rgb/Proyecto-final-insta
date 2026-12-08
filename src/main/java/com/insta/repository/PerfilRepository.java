package com.insta.repository;

import com.insta.model.Perfil;

public interface PerfilRepository {
    Perfil obtenerPerfil();
    Perfil guardar(Perfil perfil);
}
