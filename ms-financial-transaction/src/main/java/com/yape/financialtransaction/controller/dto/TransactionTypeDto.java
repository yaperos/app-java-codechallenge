package com.yape.financialtransaction.controller.dto;

import lombok.Builder;

@Builder
public record TransactionTypeDto(
    String name) {
}
