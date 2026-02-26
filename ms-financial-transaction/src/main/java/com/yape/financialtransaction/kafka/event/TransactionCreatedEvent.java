package com.yape.financialtransaction.kafka.event;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class TransactionCreatedEvent {
    private Long transactionId;
    private BigDecimal value;
}
