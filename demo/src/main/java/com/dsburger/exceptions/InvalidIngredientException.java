package com.dsburger.exceptions;

public class InvalidIngredientException extends RuntimeException {
    private static final String DEFAULT_MSG = "Ingrediente inválido ou não permitido";

    public InvalidIngredientException() {
        super(DEFAULT_MSG);
    }

    public InvalidIngredientException(String message) {
        super(message);
    }
}