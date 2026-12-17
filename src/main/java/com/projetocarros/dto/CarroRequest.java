package com.projetocarros.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Corpo de requisição das tarefas 5 (POST) e 7 (PUT).
 * As validações aqui são aplicadas pelo @Valid no controller.
 */
public record CarroRequest(

        @NotBlank(message = "A marca é obrigatória.")
        @Size(max = 50, message = "A marca deve ter no máximo 50 caracteres.")
        String marca,

        @NotBlank(message = "O modelo é obrigatório.")
        @Size(max = 100, message = "O modelo deve ter no máximo 100 caracteres.")
        String modelo,

        @NotNull(message = "O ano é obrigatório.")
        Integer ano,

        @NotBlank(message = "A placa é obrigatória.")
        @Size(max = 10, message = "A placa deve ter no máximo 10 caracteres.")
        String placa,

        @Size(max = 30, message = "A cor deve ter no máximo 30 caracteres.")
        String cor,

        @NotNull(message = "O preço é obrigatório.")
        @Positive(message = "O preço deve ser maior que zero.")
        BigDecimal preco,

        @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
        String descricao
) {
}
