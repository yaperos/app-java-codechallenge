package com.pe.yape.antifraude.application.service;

import com.pe.yape.antifraude.domain.model.FraudValidation;
import com.pe.yape.antifraude.domain.port.input.ValidateTransactionUseCase;
import com.pe.yape.antifraude.domain.port.output.ValidationResultPublisherPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AntiFraudService implements ValidateTransactionUseCase {


    private final ValidationResultPublisherPort publisher;

    @Override
    public Mono<Void> validate(UUID transactionId, BigDecimal value) {
        log.info("Iniciando análisis de fraude para Transacción: {}", transactionId);

        FraudValidation analysis = FraudValidation.analyze(transactionId, value);


        log.info("Análisis guardado. Resultado: {}", analysis.getResult());
        return publisher.sendResult(analysis.getTransactionId(), analysis.getResult());

    }
}