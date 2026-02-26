package com.yape.financialtransaction.service;

import com.yape.financialtransaction.controller.dto.CreateTransactionRequestDto;
import com.yape.financialtransaction.controller.dto.CreateTransactionResponseDto;
import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;

import java.util.UUID;

public interface TransactionService {
    CreateTransactionResponseDto createTransaction(CreateTransactionRequestDto createTransactionRequestDto);
    RetrieveTransactionResponseDto retrieveTransaction(UUID transactionExternalId);
    void updateTransactionStatus(Long transactionId, Integer status);
}
