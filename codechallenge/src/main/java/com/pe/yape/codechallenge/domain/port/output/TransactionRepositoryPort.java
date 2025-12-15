package com.pe.yape.codechallenge.domain.port.output;

import com.pe.yape.codechallenge.domain.model.Transaction;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;


@Repository
public interface TransactionRepositoryPort{
    Mono<Transaction> save(Transaction transaction);
    Mono<Transaction> findById(UUID id);
}
