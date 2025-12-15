package com.pe.yape.codechallenge.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private String transactionExternalId;
    private TransactionType type;

    private LocalDateTime createdAt;
    private BigDecimal value;
    private TransactionStatus status;
    private String accountExternalDebit;
    private String accountExternalCredit;

    public static Transaction create(BigDecimal value, Integer typeId, String accountExternalDebit, String accountExternalCredit) {
        Transaction t = new Transaction();
        t.value = value;
        t.accountExternalDebit = accountExternalDebit;
        t.accountExternalCredit = accountExternalCredit;
        t.type = TransactionType.fromId(typeId);
        t.status = TransactionStatus.PENDING;
        t.createdAt = LocalDateTime.now();

        return t;
    }

    public void updateStatus(TransactionStatus newStatus) {
        this.status = newStatus;
    }
}
