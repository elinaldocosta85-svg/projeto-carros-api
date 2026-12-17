package com.projetocarros.repository;

import com.projetocarros.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Tarefa 4 do Trello: Carro Repository com operações de CRUD do JPA.
 */
public interface CarroRepository extends JpaRepository<Carro, Long> {

    /**
     * Verifica se já existe um carro com a placa informada (ignora maiúsculas/minúsculas).
     * Usado no cadastro (POST) para garantir placa única.
     */
    boolean existsByPlacaIgnoreCase(String placa);

    /**
     * Verifica se outro carro (diferente de id) já usa a placa informada.
     * Usado na edição (PUT) para não conflitar com o próprio registro.
     */
    boolean existsByPlacaIgnoreCaseAndIdNot(String placa, Long id);
}
