package com.yape.financialtransaction.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransactionValidatedEvent {
    private Long transactionId;
    private Integer statusId;
}
