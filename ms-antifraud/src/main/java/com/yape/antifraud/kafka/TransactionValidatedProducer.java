package com.yape.antifraud.kafka;

import com.yape.antifraud.kafka.event.TransactionValidatedEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransactionValidatedProducer {
    private final KafkaTemplate<String, TransactionValidatedEvent> kafkaTemplate;

    public TransactionValidatedProducer(KafkaTemplate<String, TransactionValidatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Value("${app.kafka.topics.transaction-validated.name}")
    private String topic;

    public void produce(TransactionValidatedEvent event) {
        kafkaTemplate.send(topic, event);
    }
}
