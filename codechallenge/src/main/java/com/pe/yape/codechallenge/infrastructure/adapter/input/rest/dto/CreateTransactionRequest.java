package com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class CreateTransactionRequest {
    @NotNull
    private String accountExternalIdDebit;
    @NotNull private String accountExternalIdCredit;
    @NotNull private Integer tranferTypeId;
    @NotNull @Positive
    private BigDecimal value;
}
