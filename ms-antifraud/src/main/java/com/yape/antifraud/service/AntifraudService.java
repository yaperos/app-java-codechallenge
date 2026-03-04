package com.yape.antifraud.service;

import com.yape.antifraud.kafka.event.TransactionCreatedEvent;

public interface AntifraudService {
    void validateTransaction(TransactionCreatedEvent event);
}
