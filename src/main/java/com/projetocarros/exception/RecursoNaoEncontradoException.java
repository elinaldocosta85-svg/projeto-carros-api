package com.projetocarros.exception;

/**
 * Lançada quando um carro não é encontrado por ID (retorna HTTP 404).
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}
