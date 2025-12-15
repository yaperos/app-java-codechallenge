package com.pe.yape.antifraude.infrastructure.adapter.output.event;

import com.pe.yape.antifraude.domain.model.ValidationStatus;
import com.pe.yape.antifraude.domain.port.output.ValidationResultPublisherPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.kafka.sender.KafkaSender;
import reactor.kafka.sender.SenderRecord;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaResultPublisher implements ValidationResultPublisherPort {

    private final KafkaSender<String, String> kafkaSender;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> sendResult(UUID transactionId, ValidationStatus status) {
        return Mono.fromCallable(() -> {
            Map<String, String> payload = new HashMap<>();
            payload.put("id", transactionId.toString());
            payload.put("status", status.name());
            return objectMapper.writeValueAsString(payload);
        }).flatMap(json -> {
            SenderRecord<String, String, Integer> record = SenderRecord.create(
                    new ProducerRecord<>("transaction-validation-result", transactionId.toString(), json),
                    1
            );
            return kafkaSender.send(Mono.just(record)).next();
        }).then();
    }
}
