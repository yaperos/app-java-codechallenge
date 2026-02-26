package com.yape.antifraud.service.impl;

import com.yape.antifraud.kafka.TransactionValidatedProducer;
import com.yape.antifraud.kafka.event.TransactionCreatedEvent;
import com.yape.antifraud.kafka.event.TransactionValidatedEvent;
import com.yape.antifraud.model.TransactionStatus;
import com.yape.antifraud.service.AntifraudService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AntifraudServiceImpl implements AntifraudService {
    private final TransactionValidatedProducer transactionValidatedProducer;

    public AntifraudServiceImpl(TransactionValidatedProducer transactionValidatedProducer) {
        this.transactionValidatedProducer = transactionValidatedProducer;
    }

    @Value("${app.transaction.max-amount}")
    private BigDecimal valueMaxLimit;

    @Override
    public void validateTransaction(TransactionCreatedEvent event) {
        TransactionStatus transactionStatus = event.getValue().compareTo(valueMaxLimit) > 0
                ? TransactionStatus.REJECTED
                : TransactionStatus.APPROVED;

        transactionValidatedProducer.produce(TransactionValidatedEvent.builder()
            .transactionId(event.getTransactionId())
            .statusId(transactionStatus.ordinal())
            .build());
    }
}
