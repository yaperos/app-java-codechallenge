package com.pe.yape.codechallenge.domain.port.input;

import com.pe.yape.codechallenge.application.dto.CreateTransactionCommand;
import com.pe.yape.codechallenge.domain.model.Transaction;
import reactor.core.publisher.Mono;

public interface CreateTransactionUseCase {
    Mono<Transaction> create(CreateTransactionCommand command);
}
