package com.insta.config;

import com.insta.model.Feed;
import com.insta.repository.InMemoryPerfilRepository;
import com.insta.repository.InMemoryPublicacionRepository;
import com.insta.repository.PerfilRepository;
import com.insta.repository.PublicacionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public PublicacionRepository publicacionRepository() {
        return new InMemoryPublicacionRepository();
    }

    @Bean
    public PerfilRepository perfilRepository() {
        return new InMemoryPerfilRepository();
    }

    @Bean
    public Feed feed() {
        return new Feed();
    }
}
