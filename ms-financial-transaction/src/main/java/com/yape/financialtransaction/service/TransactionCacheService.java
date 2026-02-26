package com.yape.financialtransaction.service;

import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;

import java.util.Optional;
import java.util.UUID;

public interface TransactionCacheService {
    Optional<RetrieveTransactionResponseDto> getFromCache(UUID key);
    void saveToCache(UUID key, RetrieveTransactionResponseDto value);
}
