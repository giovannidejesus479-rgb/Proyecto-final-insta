package com.insta.repository;

import com.insta.model.Perfil;

import java.util.concurrent.atomic.AtomicReference;

public class InMemoryPerfilRepository implements PerfilRepository {

    private final AtomicReference<Perfil> perfilActivo = new AtomicReference<>(
            new Perfil("mi_perfil", "Cuenta Principal", "Simulación de red social en Java y Spring Boot")
    );

    @Override
    public Perfil obtenerPerfil() {
        return perfilActivo.get();
    }

    @Override
    public Perfil guardar(Perfil perfil) {
        perfilActivo.set(perfil);
        return perfil;
    }
}
