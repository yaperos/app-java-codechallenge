package com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.repository;

import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

@Repository
public interface TransactionReactiveRepository extends ReactiveCrudRepository<TransactionEntity, UUID> {

}
