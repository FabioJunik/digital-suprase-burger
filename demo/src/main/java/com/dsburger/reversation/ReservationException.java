package com.dsburger.reversation;

public class ReservationException extends RuntimeException {
    private static final String DEFAULT_MSG = "Erro na reserva de mesas";

    public ReservationException() {
        super(DEFAULT_MSG);
    }

    public ReservationException(String message) {
        super(message);
    }
}