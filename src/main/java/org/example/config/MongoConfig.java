package org.example.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración para crear y exponer un MongoClient compartido.
 * La URI se lee desde la propiedad `spring.data.mongodb.uri`.
 */
@Configuration
public class MongoConfig {

    @Value("${spring.data.mongodb.uri}")
    private String mongoUri;

    /**
     * Crea el bean MongoClient usando la URI configurada.
     * Se encapsula la creación en try/catch para lanzar runtime en caso de error.
     *
     * @return MongoClient conectado a la URI configurada
     */
    @Bean
    public MongoClient mongoClient() {
        try {
            return MongoClients.create(mongoUri);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create MongoClient", e);
        }
    }

}

