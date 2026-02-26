package com.yape.financialtransaction.util;

import com.yape.financialtransaction.controller.dto.CreateTransactionRequestDto;
import com.yape.financialtransaction.controller.dto.CreateTransactionResponseDto;
import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;
import com.yape.financialtransaction.controller.dto.TransactionStatusDto;
import com.yape.financialtransaction.controller.dto.TransactionTypeDto;
import com.yape.financialtransaction.kafka.event.TransactionCreatedEvent;
import com.yape.financialtransaction.model.TransactionStatus;
import com.yape.financialtransaction.model.TransactionType;
import com.yape.financialtransaction.repository.entity.Transaction;

public interface TransactionMapper {
    static Transaction toEntity(CreateTransactionRequestDto requestDto) {
        return Transaction.builder()
            .accountExternalIdDebit(requestDto.accountExternalIdDebit())
            .accountExternalIdCredit(requestDto.accountExternalIdCredit())
            .transactionTypeId(requestDto.transactionTypeId())
            .value(requestDto.value())
            .build();
    }

    static CreateTransactionResponseDto toCreateTransactionResponseDto(Transaction transaction) {
        return CreateTransactionResponseDto.builder()
            .transactionExternalId(transaction.getTransactionExternalId())
            .transactionType(TransactionTypeDto.builder()
                .name(TransactionType.nameFromId(transaction.getTransactionTypeId()))
                .build())
            .transactionStatus(TransactionStatusDto.builder()
                .name(TransactionStatus.nameFromId(transaction.getStatusId()))
                .build())
            .value(transaction.getValue())
            .createdAt(transaction.getCreatedAt().toString())
            .build();
    }

    static RetrieveTransactionResponseDto toRetrieveTransactionResponseDto(Transaction transaction) {
        return RetrieveTransactionResponseDto.builder()
            .transactionExternalId(transaction.getTransactionExternalId())
            .transactionType(TransactionTypeDto.builder()
                .name(TransactionType.nameFromId(transaction.getTransactionTypeId()))
                .build())
            .transactionStatus(TransactionStatusDto.builder()
                .name(TransactionStatus.nameFromId(transaction.getStatusId()))
                .build())
            .value(transaction.getValue())
            .createdAt(transaction.getCreatedAt().toString())
            .build();
    }

    static TransactionCreatedEvent toTransactionCreatedEvent(Transaction transaction) {
        return TransactionCreatedEvent.builder()
            .transactionId(transaction.getId())
            .value(transaction.getValue())
            .build();
    }
}
