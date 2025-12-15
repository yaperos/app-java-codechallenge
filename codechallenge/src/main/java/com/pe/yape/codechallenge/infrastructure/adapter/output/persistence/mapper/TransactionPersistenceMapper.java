package com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.mapper;

import com.pe.yape.codechallenge.domain.model.Transaction;
import com.pe.yape.codechallenge.infrastructure.adapter.output.persistence.entity.TransactionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionPersistenceMapper {

    @Mapping(target = "status", expression = "java(transaction.getStatus().name())")
    @Mapping(target = "transferTypeId", expression = "java(transaction.getType().getId())")
    @Mapping(target = "createdAt", expression = "java(transaction.getCreatedAt())")
    @Mapping(target = "value", expression = "java(transaction.getValue())")
    @Mapping(target = "accountExternalIdDebit", expression = "java(transaction.getAccountExternalDebit())")
    @Mapping(target = "accountExternalIdCredit", expression = "java(transaction.getAccountExternalCredit())")
    TransactionEntity toEntity(Transaction transaction);

    @Mapping(target = "status", expression = "java(com.pe.yape.codechallenge.domain.model.TransactionStatus.valueOf(entity.getStatus()))")
    @Mapping(target = "type", expression = "java(com.pe.yape.codechallenge.domain.model.TransactionType.fromId(entity.getTransferTypeId()))")
    @Mapping(target = "accountExternalDebit", expression = "java(entity.getAccountExternalIdDebit())")
    @Mapping(target = "accountExternalCredit", expression = "java(entity.getAccountExternalIdCredit())")
    Transaction toDomain(TransactionEntity entity);
}
