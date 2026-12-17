package com.projetocarros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da API REST para cadastro e gerenciamento de carros.
 * Tarefas 1 e 2 do Trello: projeto Spring Boot configurado com PostgreSQL.
 */
@SpringBootApplication
public class ProjetoCarrosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjetoCarrosApiApplication.class, args);
    }
}
