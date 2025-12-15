package com.pe.yape.codechallenge.application.mapper;

import com.pe.yape.codechallenge.application.dto.CreateTransactionCommand;
import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.CreateTransactionRequest;
import com.pe.yape.codechallenge.infrastructure.adapter.input.rest.dto.TransactionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionDtoMapper {
    @Mapping(target = "transferTypeId", source = "tranferTypeId")
    CreateTransactionCommand toCommand(CreateTransactionRequest request);

    @Mapping(target = "transactionType.name", source = "type")
    @Mapping(target = "transactionStatus.name", source = "status")
    TransactionResponse toResponse(Transaction transaction);
}
