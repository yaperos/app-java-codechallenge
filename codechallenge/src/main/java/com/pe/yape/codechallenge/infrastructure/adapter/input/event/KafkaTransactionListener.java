package com.pe.yape.codechallenge.infrastructure.adapter.input.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.port.input.UpdateTransactionStatusUseCase;
import com.pe.yape.codechallenge.infrastructure.adapter.input.event.dto.ValidationResultDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaTransactionListener {

    private final UpdateTransactionStatusUseCase updateUseCase;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "transaction-validation-result", groupId = "${yape.kafka.consumer.group-id:transaction-group-v2}")
    public void handleValidationResult(String message) {
        log.debug("Mensaje recibido de Kafka: {}", message);

        try {
            ValidationResultDto result = objectMapper.readValue(message, ValidationResultDto.class);

            String uuidString = result.getId();
            TransactionStatus status = TransactionStatus.valueOf(result.getStatus());


            updateUseCase.updateStatus(uuidString, status)
                    .subscribe(
                            success -> log.debug("Estado actualizado correctamente para {}", uuidString),
                            error -> log.error("Error actualizando estado para {}", uuidString, error)
                    );

        } catch (IllegalArgumentException e) {
            log.error("Error de formato en ID o Status: {}", message, e);
        } catch (Exception e) {
            log.error("Error procesando mensaje de validación", e);
        }
    }
}
