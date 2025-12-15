package com.pe.yape.codechallenge.domain.port.input;

import com.pe.yape.codechallenge.domain.model.Transaction;
import reactor.core.publisher.Mono;

import java.util.UUID;


public interface RetrieveTransactionUseCase {
    Mono<Transaction> getTransaction(UUID transactionExternalId);
}
