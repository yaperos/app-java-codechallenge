package com.pe.yape.codechallenge.domain.exception;

import java.util.UUID;

public class TransactionNotFoundException extends RuntimeException {
    public TransactionNotFoundException(UUID id) {
        super("No se encontró la transacción con ID: " + id);
    }
}
