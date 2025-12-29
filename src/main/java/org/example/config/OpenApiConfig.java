package org.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de OpenAPI/Swagger para la documentación de la API.
 * Lee versión y nombre de la aplicación desde propiedades.
 */
@Configuration
public class OpenApiConfig {

    @Value("${app.version}")
    private String version;

    /**
     * Observación: la propiedad usada aquí es `spring.application.name`.
     * En `application.properties` puede existir una clave distinta (p.ej. spring.application.nome).
     * Si existe discrepancia, se usará el valor por defecto "nome".
     */
    @Value("${spring.application.name:nome}")
    private String appName;

    //http://localhost:8080/swagger-ui/swagger-ui/index.html
    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info().title(appName)
                        .description("API service in Swagger framework")
                        .version(version)
                );
    }
}
