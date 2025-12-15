package com.pe.yape.codechallenge.domain.port.input;

import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import reactor.core.publisher.Mono;

public interface UpdateTransactionStatusUseCase {
    Mono<Void> updateStatus(String transactionId, TransactionStatus newStatus);
}
