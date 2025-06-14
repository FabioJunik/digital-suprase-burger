package com.dsburger.exceptions;

public class InvalidBurgerException extends RuntimeException {
    private static final String DEFAULT_MSG = "Operação inválida: regras de montagem do hambúrguer violadas";

    public InvalidBurgerException() {
        super(DEFAULT_MSG);
    }

    public InvalidBurgerException(String message) {
        super(message);
    }
}