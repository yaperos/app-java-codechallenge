package com.pe.yape.codechallenge.infrastructure.adapter.input.rest;

import com.pe.yape.codechallenge.application.dto.CreateTransactionCommand;
import com.pe.yape.codechallenge.application.mapper.TransactionDtoMapper;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.domain.port.input.CreateTransactionUseCase;
import com.pe.yape.codechallenge.domain.port.input.RetrieveTransactionUseCase;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.CreateTransactionRequest;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.TransactionResponse;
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
class TransactionControllerTest {

    @Mock
    private CreateTransactionUseCase createUseCase;

    @Mock
    private RetrieveTransactionUseCase retrieveUseCase;

    @Mock
    private TransactionDtoMapper mapper;

    @InjectMocks
    private TransactionController transactionController;

    @Test
    void create_shouldReturnTransactionResponse() {
        CreateTransactionRequest request = new CreateTransactionRequest();
        CreateTransactionCommand command = new CreateTransactionCommand(UUID.randomUUID(), UUID.randomUUID(), 1, BigDecimal.TEN);
        Transaction transaction = new Transaction();
        TransactionResponse response = TransactionResponse.builder().build();

        when(mapper.toCommand(request)).thenReturn(command);
        when(createUseCase.create(command)).thenReturn(Mono.just(transaction));
        when(mapper.toResponse(transaction)).thenReturn(response);

        StepVerifier.create(transactionController.create(request))
                .expectNext(response)
                .verifyComplete();
    }

    @Test
    void getById_shouldReturnTransactionResponse() {
        UUID transactionId = UUID.randomUUID();
        Transaction transaction = new Transaction();
        TransactionResponse response = TransactionResponse.builder().build();

        when(retrieveUseCase.getTransaction(transactionId)).thenReturn(Mono.just(transaction));
        when(mapper.toResponse(transaction)).thenReturn(response);

        StepVerifier.create(transactionController.getById(transactionId))
                .expectNext(response)
                .verifyComplete();
    }
}
