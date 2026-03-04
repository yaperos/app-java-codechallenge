package com.yape.antifraud.kafka.event;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TransactionValidatedEvent {
    private Long transactionId;
    private Integer statusId;
}
