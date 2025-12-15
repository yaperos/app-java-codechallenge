package com.pe.yape.codechallenge.infrastructure.adapter.output.persistence;

import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.port.output.TransactionRepositoryPort;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.entity.TransactionEntity;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.mapper.TransactionPersistenceMapper;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.repository.TransactionReactiveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TransactionPersistenceAdapter implements TransactionRepositoryPort {

    private final TransactionReactiveRepository repository;
    private final TransactionPersistenceMapper mapper;

    @Override
    public Mono<Transaction> save(Transaction transaction) {
        TransactionEntity entity = mapper.toEntity(transaction);
        return repository.save(entity)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Transaction> findById(UUID id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }
}
