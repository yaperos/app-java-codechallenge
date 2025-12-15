package com.pe.yape.codechallenge.application.mapper;

import com.pe.yape.codechallenge.application.dto.CreateTransactionCommand;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.model.TransactionType;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.CreateTransactionRequest;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.TransactionResponse;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TransactionDtoMapperTest {

    private final TransactionDtoMapper mapper = Mappers.getMapper(TransactionDtoMapper.class);

    @Test
    void toCommand_shouldMapRequestToCommand() {
        CreateTransactionRequest request = new CreateTransactionRequest();
        request.setAccountExternalIdDebit(UUID.randomUUID().toString());
        request.setAccountExternalIdCredit(UUID.randomUUID().toString());
        request.setTranferTypeId(1);
        request.setValue(BigDecimal.valueOf(1000));

        CreateTransactionCommand command = mapper.toCommand(request);

        assertNotNull(command);
        assertEquals(request.getAccountExternalIdDebit(), command.accountExternalIdDebit().toString());
        assertEquals(request.getAccountExternalIdCredit(), command.accountExternalIdCredit().toString());
        assertEquals(request.getTranferTypeId(), command.transferTypeId());
        assertEquals(request.getValue(), command.value());
    }

    @Test
    void toResponse_shouldMapTransactionToResponse() {
        Transaction transaction = Transaction.builder()
                .transactionExternalId(UUID.randomUUID().toString())
                .type(TransactionType.CREDIT)
                .status(TransactionStatus.APPROVED)
                .value(BigDecimal.valueOf(1500))
                .createdAt(LocalDateTime.now())
                .build();

        TransactionResponse response = mapper.toResponse(transaction);

        assertNotNull(response);
        assertEquals(transaction.getTransactionExternalId(), response.getTransactionExternalId().toString());
        assertEquals(transaction.getType().name(), response.getTransactionType().getName());
        assertEquals(transaction.getStatus().name(), response.getTransactionStatus().getName());
        assertEquals(transaction.getValue(), response.getValue());
        assertEquals(transaction.getCreatedAt(), response.getCreatedAt());
    }
}
