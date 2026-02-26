package com.yape.financialtransaction.controller.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
public record RetrieveTransactionResponseDto(
    UUID transactionExternalId,
    TransactionTypeDto transactionType,
    TransactionStatusDto transactionStatus,
    BigDecimal value,
    String createdAt) {
}
