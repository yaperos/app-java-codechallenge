package com.yape.financialtransaction.service.impl;

import com.yape.financialtransaction.controller.dto.CreateTransactionRequestDto;
import com.yape.financialtransaction.controller.dto.CreateTransactionResponseDto;
import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;
import com.yape.financialtransaction.exception.AppServerException;
import com.yape.financialtransaction.exception.TransactionNotFoundException;
import com.yape.financialtransaction.kafka.TransactionCreatedProducer;
import com.yape.financialtransaction.kafka.event.TransactionCreatedEvent;
import com.yape.financialtransaction.repository.TransactionRepository;
import com.yape.financialtransaction.repository.entity.Transaction;
import com.yape.financialtransaction.service.TransactionCacheService;
import com.yape.financialtransaction.service.TransactionService;
import com.yape.financialtransaction.util.TransactionMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionCacheService transactionCacheService;
    private final TransactionCreatedProducer transactionCreatedProducer;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  TransactionCacheService transactionCacheService,
                                  TransactionCreatedProducer transactionCreatedProducer) {
        this.transactionRepository = transactionRepository;
        this.transactionCacheService = transactionCacheService;
        this.transactionCreatedProducer = transactionCreatedProducer;
    }

    @Override
    public CreateTransactionResponseDto createTransaction(CreateTransactionRequestDto createTransactionRequestDto) {
        try {
            Transaction transactionEntity = TransactionMapper.toEntity(createTransactionRequestDto);
            Transaction transactionCreated = transactionRepository.save(transactionEntity);
            TransactionCreatedEvent transactionCreatedEvent =
                    TransactionMapper.toTransactionCreatedEvent(transactionCreated);
            transactionCreatedProducer.produce(transactionCreatedEvent);
            return TransactionMapper.toCreateTransactionResponseDto(transactionCreated);
        } catch (Exception e) {
            throw new AppServerException(e);
        }
    }

    @Override
    public RetrieveTransactionResponseDto retrieveTransaction(UUID transactionExternalId) {
        Optional<RetrieveTransactionResponseDto> transactionResponseDtoCache =
                transactionCacheService.getFromCache(transactionExternalId);
        if (transactionResponseDtoCache.isPresent()) {
            return transactionResponseDtoCache.get();
        }

        Optional<Transaction> transactionRegister;
        try {
            transactionRegister = transactionRepository.findByTransactionExternalId(transactionExternalId);
        } catch (Exception e) {
            throw new AppServerException(e);
        }

        if (transactionRegister.isEmpty()) {
            log.error("Transaction with external ID {} not found", transactionExternalId);
            throw new TransactionNotFoundException();
        }
        RetrieveTransactionResponseDto response =
                TransactionMapper.toRetrieveTransactionResponseDto(transactionRegister.get());
        transactionCacheService.saveToCache(transactionExternalId, response);
        return response;
    }

    @Transactional
    @Override
    public void updateTransactionStatus(Long transactionId, Integer statusId) {
        try {
            transactionRepository.updateStatusIdById(transactionId, statusId);
        } catch (Exception e) {
            throw new AppServerException(e);
        }
    }
}
