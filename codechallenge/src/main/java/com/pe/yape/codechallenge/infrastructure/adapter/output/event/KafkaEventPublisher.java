package com.pe.yape.codechallenge.infrastructure.adapter.output.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.port.output.EventPublisherPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.kafka.sender.KafkaSender;
import reactor.kafka.sender.SenderRecord;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaEventPublisher implements EventPublisherPort {

    private final KafkaSender<String, String> kafkaSender;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> publishTransactionCreated(Transaction transaction) {
        String topic = "transaction-created";
        String key = transaction.getTransactionExternalId();

        return Mono.fromCallable(() -> objectMapper.writeValueAsString(transaction))
                .flatMap(jsonPayload -> {
                    SenderRecord<String, String, Integer> record = SenderRecord.create(
                            new ProducerRecord<>(topic, key, jsonPayload),
                            1
                    );

                    return kafkaSender.send(Mono.just(record))
                            .next()
                            .doOnNext(result -> log.info("Evento enviado a Kafka: {}", key))
                            .then();
                });
    }
}