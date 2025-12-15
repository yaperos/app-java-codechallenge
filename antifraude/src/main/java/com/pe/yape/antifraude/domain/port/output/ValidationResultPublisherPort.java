package com.pe.yape.antifraude.domain.port.output;

import com.pe.yape.antifraude.domain.model.ValidationStatus;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ValidationResultPublisherPort {
    Mono<Void> sendResult(UUID transactionId, ValidationStatus status);
}
