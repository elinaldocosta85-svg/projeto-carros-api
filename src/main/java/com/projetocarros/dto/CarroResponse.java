package com.projetocarros.dto;

import com.projetocarros.model.Carro;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Corpo de resposta das tarefas 5, 6 e 7 (POST, GET e PUT).
 */
public record CarroResponse(
        Long id,
        String marca,
        String modelo,
        Integer ano,
        String placa,
        String cor,
        BigDecimal preco,
        String descricao,
        LocalDateTime createdAt
) {

    public static CarroResponse from(Carro carro) {
        return new CarroResponse(
                carro.getId(),
                carro.getMarca(),
                carro.getModelo(),
                carro.getAno(),
                carro.getPlaca(),
                carro.getCor(),
                carro.getPreco(),
                carro.getDescricao(),
                carro.getCreatedAt()
        );
    }
}
