package com.pe.yape.codechallenge.domain.port.output;

import com.pe.yape.codechallenge.domain.model.Transaction;
import reactor.core.publisher.Mono;

public interface EventPublisherPort {
    Mono<Void> publishTransactionCreated(Transaction transaction);
}
