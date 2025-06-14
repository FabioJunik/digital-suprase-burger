package com.dsburger.exceptions;

public class InvalidDrinkException extends RuntimeException {
    private static final String DEFAULT_MSG = "Erro na criação ou validação de bebida";

    public InvalidDrinkException() {
        super(DEFAULT_MSG);
    }

    public InvalidDrinkException(String message) {
        super(message);
    }
}