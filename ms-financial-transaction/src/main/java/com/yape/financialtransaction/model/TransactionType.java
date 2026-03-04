package com.yape.financialtransaction.model;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum TransactionType {
    DEPOSIT,
    WITHDRAWAL;

    public static String nameFromId(Integer id) {
        return TransactionType.values()[id].name();
    }
}
