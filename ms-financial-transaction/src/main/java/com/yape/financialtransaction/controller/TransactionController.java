package com.yape.financialtransaction.controller;

import com.yape.financialtransaction.controller.dto.CreateTransactionRequestDto;
import com.yape.financialtransaction.controller.dto.CreateTransactionResponseDto;
import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;
import com.yape.financialtransaction.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequestMapping("/transaction")
@RestController
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<CreateTransactionResponseDto> createTransaction(
            @Valid @RequestBody CreateTransactionRequestDto request) {
        return ResponseEntity.ok(transactionService.createTransaction(request));
    }

    @GetMapping("/{transactionExternalId}")
    public ResponseEntity<RetrieveTransactionResponseDto> retrieveTransaction(
            @PathVariable UUID transactionExternalId) {
        return ResponseEntity.ok(transactionService.retrieveTransaction(transactionExternalId));
    }
}
