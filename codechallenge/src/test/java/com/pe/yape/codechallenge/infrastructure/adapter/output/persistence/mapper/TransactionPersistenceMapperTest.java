package com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.mapper;

import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.model.TransactionType;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.entity.TransactionEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TransactionPersistenceMapperTest {

    private final TransactionPersistenceMapper mapper = Mappers.getMapper(TransactionPersistenceMapper.class);

    @Test
    void toEntity_shouldMapTransactionToEntity() {
        Transaction transaction = Transaction.builder()
                .transactionExternalId(UUID.randomUUID().toString())
                .type(TransactionType.DEBIT)
                .status(TransactionStatus.PENDING)
                .value(BigDecimal.valueOf(200))
                .createdAt(LocalDateTime.now())
                .accountExternalDebit("debit-id")
                .accountExternalCredit("credit-id")
                .build();

        TransactionEntity entity = mapper.toEntity(transaction);

        assertNotNull(entity);
        assertEquals(transaction.getTransactionExternalId(), entity.getTransactionExternalId().toString());
        assertEquals(transaction.getType().getId(), entity.getTransferTypeId());
        assertEquals(transaction.getStatus().name(), entity.getStatus());
        assertEquals(transaction.getValue(), entity.getValue());
        assertEquals(transaction.getCreatedAt(), entity.getCreatedAt());
        assertEquals(transaction.getAccountExternalDebit(), entity.getAccountExternalIdDebit());
        assertEquals(transaction.getAccountExternalCredit(), entity.getAccountExternalIdCredit());
    }

    @Test
    void toDomain_shouldMapEntityToTransaction() {
        TransactionEntity entity = TransactionEntity.builder()
                .transactionExternalId(UUID.randomUUID())
                .transferTypeId(0)
                .status(TransactionStatus.REJECTED.name())
                .value(BigDecimal.valueOf(500))
                .createdAt(LocalDateTime.now())
                .accountExternalIdDebit("debit-id")
                .accountExternalIdCredit("credit-id")
                .build();

        Transaction transaction = mapper.toDomain(entity);

        assertNotNull(transaction);
        assertEquals(entity.getTransactionExternalId().toString(), transaction.getTransactionExternalId());
        assertEquals(TransactionType.fromId(entity.getTransferTypeId()), transaction.getType());
        assertEquals(entity.getStatus(), transaction.getStatus().name());
        assertEquals(entity.getValue(), transaction.getValue());
        assertEquals(entity.getCreatedAt(), transaction.getCreatedAt());
        assertEquals(entity.getAccountExternalIdDebit(), transaction.getAccountExternalDebit());
        assertEquals(entity.getAccountExternalIdCredit(), transaction.getAccountExternalCredit());
    }
}
