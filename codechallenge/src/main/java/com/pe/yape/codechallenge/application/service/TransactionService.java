package com.pe.yape.codechallenge.application.service;

import com.pe.yape.codechallenge.application.dto.CreateTransactionCommand;
import com.pe.yape.codechallenge.domain.exception.TransactionNotFoundException;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.port.input.CreateTransactionUseCase;
import com.pe.yape.codechallenge.domain.port.input.RetrieveTransactionUseCase;
import com.pe.yape.codechallenge.domain.port.input.UpdateTransactionStatusUseCase;
import com.pe.yape.codechallenge.domain.port.output.EventPublisherPort;
import com.pe.yape.codechallenge.domain.port.output.TransactionRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService implements CreateTransactionUseCase, RetrieveTransactionUseCase, UpdateTransactionStatusUseCase {
    private final TransactionRepositoryPort repositoryPort;
    private final EventPublisherPort eventPublisherPort;

    @Override
    public Mono<Transaction> create(CreateTransactionCommand command) {
        if (command.accountExternalIdDebit().equals(command.accountExternalIdCredit())) {
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        }
        Transaction transaction = Transaction.create(command.value(),
                command.transferTypeId(), command.accountExternalIdDebit().toString(), command.accountExternalIdCredit().toString());

        return repositoryPort.save(transaction)
                .flatMap(saved -> eventPublisherPort.publishTransactionCreated(saved)
                        .thenReturn(saved));
    }

    @Override
    public Mono<Transaction> getTransaction(UUID transactionExternalId) {
        return repositoryPort.findById(transactionExternalId)

                .switchIfEmpty(Mono.error(new TransactionNotFoundException(transactionExternalId)))
                .doOnSuccess(t -> log.info("Transacción recuperada: {}", t.getTransactionExternalId()));
    }

    @Override
    public Mono<Void> updateStatus(String transactionId, TransactionStatus newStatus) {
        return repositoryPort.findById(UUID.fromString(transactionId))
                .flatMap(transaction -> {

                    transaction.updateStatus(newStatus);
                    log.info("Actualizando transacción {} a estado {}", transactionId, newStatus);

                     return repositoryPort.save(transaction);
                })
                .doOnSuccess(t -> log.info("Transacción {} actualizada exitosamente", t.getTransactionExternalId()))
                 .switchIfEmpty(Mono.fromRunnable(() ->
                        log.warn("Se intentó actualizar una transacción inexistente: {}", transactionId)
                ))
                .then();
    }
}
