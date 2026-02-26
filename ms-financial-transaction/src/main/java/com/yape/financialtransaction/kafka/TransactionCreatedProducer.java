package com.yape.financialtransaction.kafka;

import com.yape.financialtransaction.kafka.event.TransactionCreatedEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransactionCreatedProducer {
    private final KafkaTemplate<String, TransactionCreatedEvent> kafkaTemplate;

    public TransactionCreatedProducer(KafkaTemplate<String, TransactionCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Value("${app.kafka.topics.transaction-created.name}")
    private String topic;

    public void produce(TransactionCreatedEvent event) {
        kafkaTemplate.send(topic, event);
    }
}
