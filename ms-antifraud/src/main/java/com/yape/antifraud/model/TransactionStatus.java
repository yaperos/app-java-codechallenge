package com.yape.antifraud.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransactionStatus {
    PENDING,
    APPROVED,
    REJECTED;
}
