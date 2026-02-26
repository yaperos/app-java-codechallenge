package com.yape.financialtransaction.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransactionStatus {
    PENDING,
    APPROVED,
    REJECTED;

    public static String nameFromId(Integer id) {
        return TransactionStatus.values()[id].name();
    }
}
