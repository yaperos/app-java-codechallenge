package com.yape.antifraud.kafka;

import com.yape.antifraud.kafka.event.TransactionCreatedEvent;
import com.yape.antifraud.service.AntifraudService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionCreatedConsumer {
    private final AntifraudService antifraudService;

    public TransactionCreatedConsumer(AntifraudService antifraudService) {
        this.antifraudService = antifraudService;
    }

    @KafkaListener(
        topics = "${app.kafka.topics.transaction-created.name}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(TransactionCreatedEvent event) {
        antifraudService.validateTransaction(event);
    }
}
