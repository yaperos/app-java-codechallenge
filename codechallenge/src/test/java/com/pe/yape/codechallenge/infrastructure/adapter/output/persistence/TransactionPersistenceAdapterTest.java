package com.pe.yape.codechallenge.infrastructure.adapter.output.persistence;

import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.entity.TransactionEntity;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.mapper.TransactionPersistenceMapper;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.repository.TransactionReactiveRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionPersistenceAdapterTest {

    @Mock
    private TransactionReactiveRepository repository;

    @Mock
    private TransactionPersistenceMapper mapper;

    @InjectMocks
    private TransactionPersistenceAdapter transactionPersistenceAdapter;

    @Test
    void save_shouldReturnTransaction() {
        Transaction transaction = new Transaction();
        TransactionEntity entity = new TransactionEntity();

        when(mapper.toEntity(transaction)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(Mono.just(entity));
        when(mapper.toDomain(entity)).thenReturn(transaction);

        StepVerifier.create(transactionPersistenceAdapter.save(transaction))
                .expectNext(transaction)
                .verifyComplete();
    }

    @Test
    void findById_shouldReturnTransaction_whenFound() {
        UUID transactionId = UUID.randomUUID();
        TransactionEntity entity = new TransactionEntity();
        Transaction transaction = new Transaction();

        when(repository.findById(transactionId)).thenReturn(Mono.just(entity));
        when(mapper.toDomain(entity)).thenReturn(transaction);

        StepVerifier.create(transactionPersistenceAdapter.findById(transactionId))
                .expectNext(transaction)
                .verifyComplete();
    }

    @Test
    void findById_shouldReturnEmpty_whenNotFound() {
        UUID transactionId = UUID.randomUUID();

        when(repository.findById(transactionId)).thenReturn(Mono.empty());

        StepVerifier.create(transactionPersistenceAdapter.findById(transactionId))
                .verifyComplete();
    }
}
