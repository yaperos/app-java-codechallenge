package com.yape.antifraud.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class TransactionCreatedEvent {
    private Long transactionId;
    private BigDecimal value;
}
