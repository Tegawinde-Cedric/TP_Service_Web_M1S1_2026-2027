package com.travauxPratiques.CourseTp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI coursOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestion des Cours (CourseTp)")
                        .version("1.0.0")
                        .description("""
                                API REST pour la gestion des cours universitaires :
                                - CRUD complet 
                                - Pagination et tri 
                                - Modification partielle conforme RFC 6902 
                                - Gestion centralisée des erreurs
                                """)
                        .contact(new Contact().name("TP Spring Boot")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Serveur local")
                ));
    }
}
