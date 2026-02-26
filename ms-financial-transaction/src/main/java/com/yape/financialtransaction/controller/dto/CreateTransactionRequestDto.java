package com.yape.financialtransaction.controller.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.Range;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateTransactionRequestDto(
    @NotNull
    UUID accountExternalIdDebit,
    @NotNull
    UUID accountExternalIdCredit,
    @NotNull
    @Range(min = 0, max = 1, message = "El valor solo puede ser 0:DEPOSIT o 1:WITHDRAWAL")
    Integer transactionTypeId,
    @NotNull
    @Positive(message = "El valor de la transacción debe ser mayor a cero")
    BigDecimal value) {
}
