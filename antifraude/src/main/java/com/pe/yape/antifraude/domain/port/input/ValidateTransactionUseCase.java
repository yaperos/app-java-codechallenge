package com.pe.yape.antifraude.domain.port.input;

import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.UUID;

public interface ValidateTransactionUseCase {
    Mono<Void> validate(UUID transactionId, BigDecimal value);
}