package com.projetocarros.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Tarefa 8 do Trello: configuração do Swagger/OpenAPI (springdoc).
 * A documentação fica disponível em /swagger-ui.html.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI projetoCarrosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Projeto Carros API")
                        .description("API REST para cadastro e gerenciamento de carros. "
                                + "Endpoints: cadastrar (POST), listar e buscar por ID (GET), "
                                + "editar (PUT) e excluir (DELETE).")
                        .version("0.0.1-SNAPSHOT")
                        .contact(new Contact().name("Equipe Projeto Carros"))
                        .license(new License().name("Uso acadêmico")));
    }
}
