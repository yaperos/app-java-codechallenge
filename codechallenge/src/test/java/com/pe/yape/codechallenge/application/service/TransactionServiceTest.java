package com.pe.yape.codechallenge.application.service;

import com.pe.yape.codechallenge.domain.exception.TransactionNotFoundException;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.port.output.EventPublisherPort;
import com.pe.yape.codechallenge.domain.port.output.TransactionRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepositoryPort repositoryPort;

    @Mock
    private EventPublisherPort eventPublisherPort;

    @InjectMocks
    private TransactionService transactionService;

    private Transaction transaction;

    @BeforeEach
    void setUp() {
        transaction = Transaction.builder()
                .transactionExternalId(UUID.randomUUID().toString())
                .value(BigDecimal.TEN)
                .status(TransactionStatus.PENDING)
                .build();
    }

    @Test
    void getTransaction_shouldReturnTransaction_whenFound() {
        when(repositoryPort.findById(any(UUID.class))).thenReturn(Mono.just(transaction));

        StepVerifier.create(transactionService.getTransaction(UUID.fromString(transaction.getTransactionExternalId())))
                .expectNext(transaction)
                .verifyComplete();
    }

    @Test
    void getTransaction_shouldThrowException_whenNotFound() {
        when(repositoryPort.findById(any(UUID.class))).thenReturn(Mono.empty());
        UUID transactionId = UUID.randomUUID();

        StepVerifier.create(transactionService.getTransaction(transactionId))
                .expectError(TransactionNotFoundException.class)
                .verify();
    }

    @Test
    void updateStatus_shouldComplete_whenTransactionExists() {
        when(repositoryPort.findById(any(UUID.class))).thenReturn(Mono.just(transaction));
        when(repositoryPort.save(any(Transaction.class))).thenReturn(Mono.just(transaction));

        StepVerifier.create(transactionService.updateStatus(transaction.getTransactionExternalId(), TransactionStatus.APPROVED))
                .verifyComplete();
    }


}
