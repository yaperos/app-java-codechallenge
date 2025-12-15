package com.pe.yape.antifraude.infrastructure.adapter.input.event;

import com.pe.yape.antifraude.domain.port.input.ValidateTransactionUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionCreatedListener {
    private final ValidateTransactionUseCase useCase;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "transaction-created", groupId = "antifraud-service-group")
    public void handleTransactionCreated(String message) {
        try {
            JsonNode json = objectMapper.readTree(message);
            String txIdStr = json.get("transactionExternalId").asText();
            double valDouble = json.get("value").asDouble();

            UUID txId = UUID.fromString(txIdStr);
            BigDecimal value = BigDecimal.valueOf(valDouble);

            useCase.validate(txId, value)
                    .subscribe();

        } catch (Exception e) {
            log.error("Error procesando mensaje de transaccion", e);
        }
    }
}
