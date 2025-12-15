package com.pe.yape.codechallenge.infrastructure.adapter.input.rest;

import com.pe.yape.codechallenge.application.mapper.TransactionDtoMapper;
import com.pe.yape.codechallenge.domain.port.input.CreateTransactionUseCase;
import com.pe.yape.codechallenge.domain.port.input.RetrieveTransactionUseCase;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.CreateTransactionRequest;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.TransactionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;


@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final CreateTransactionUseCase createUseCase;
    private final RetrieveTransactionUseCase retrieveUseCase;
    private final TransactionDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<TransactionResponse> create(@Valid @RequestBody CreateTransactionRequest request) {
        return createUseCase.create(mapper.toCommand(request))
                .map(mapper::toResponse);
    }


    @GetMapping("/{id}")
    public Mono<TransactionResponse> getById(@PathVariable UUID id) {
        return retrieveUseCase.getTransaction(id)
                .map(mapper::toResponse);
    }
}