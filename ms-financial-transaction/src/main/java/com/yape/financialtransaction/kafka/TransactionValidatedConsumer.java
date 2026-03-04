package com.yape.financialtransaction.kafka;

import com.yape.financialtransaction.kafka.event.TransactionValidatedEvent;
import com.yape.financialtransaction.service.TransactionService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionValidatedConsumer {
    private final TransactionService transactionService;

    public TransactionValidatedConsumer(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @KafkaListener(
        topics = "${app.kafka.topics.transaction-validated.name}",
        groupId = "${spring.kafka.consumer.group-id}")
    public void consume(TransactionValidatedEvent event) {
        transactionService.updateTransactionStatus(event.getTransactionId(), event.getStatusId());
    }
}
