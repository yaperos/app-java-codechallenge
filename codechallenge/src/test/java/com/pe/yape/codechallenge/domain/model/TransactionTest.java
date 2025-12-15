package com.pe.yape.codechallenge.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void create_shouldReturnTransactionWithPendingStatus() {
        BigDecimal value = BigDecimal.valueOf(100);
        Integer typeId = 1;
        String accountExternalDebit = "debit-account";
        String accountExternalCredit = "credit-account";

        Transaction transaction = Transaction.create(value, typeId, accountExternalDebit, accountExternalCredit);

        assertNotNull(transaction);
        assertEquals(value, transaction.getValue());
        assertEquals(TransactionType.fromId(typeId), transaction.getType());
        assertEquals(TransactionStatus.PENDING, transaction.getStatus());
        assertEquals(accountExternalDebit, transaction.getAccountExternalDebit());
        assertEquals(accountExternalCredit, transaction.getAccountExternalCredit());
        assertNotNull(transaction.getCreatedAt());
    }

    @Test
    void updateStatus_shouldChangeTransactionStatus() {
        Transaction transaction = new Transaction();
        transaction.setStatus(TransactionStatus.PENDING);

        transaction.updateStatus(TransactionStatus.APPROVED);

        assertEquals(TransactionStatus.APPROVED, transaction.getStatus());
    }
}
