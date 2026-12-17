package com.projetocarros.exception;

/**
 * Lançada quando a placa informada já existe em outro carro (retorna HTTP 409).
 */
public class PlacaDuplicadaException extends RuntimeException {

    public PlacaDuplicadaException(String message) {
        super(message);
    }
}
