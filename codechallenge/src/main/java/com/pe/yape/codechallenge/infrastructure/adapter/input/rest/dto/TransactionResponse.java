package com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TransactionResponse {
    private UUID transactionExternalId;
    private TypeDto transactionType;
    private StatusDto transactionStatus;
    private BigDecimal value;
    private LocalDateTime createdAt;
}
