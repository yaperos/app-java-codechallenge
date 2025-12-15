package com.pe.yape.codechallenge.application.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.UUID;

public record CreateTransactionCommand(

        @NotNull(message = "El ID de la cuenta de débito es obligatorio")
        UUID accountExternalIdDebit,

        @NotNull(message = "El ID de la cuenta de crédito es obligatorio")
        UUID accountExternalIdCredit,

        @NotNull(message = "El tipo de transferencia es obligatorio")
        Integer transferTypeId,

        @NotNull(message = "El valor de la transacción es obligatorio")
        @Positive(message = "El valor debe ser mayor a cero")
        BigDecimal value
) {
    public CreateTransactionCommand {
        if (accountExternalIdDebit != null && accountExternalIdDebit.equals(accountExternalIdCredit)) {
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        }
    }
}
