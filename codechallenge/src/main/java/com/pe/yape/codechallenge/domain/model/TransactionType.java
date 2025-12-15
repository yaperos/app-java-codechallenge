package com.pe.yape.codechallenge.domain.model;

import lombok.Getter;

@Getter
public enum TransactionType {
    DEBIT(0),
    CREDIT(1);

    private final int id;

    TransactionType(int id) {
        this.id = id;
    }

    public static TransactionType fromId(Integer id) {
        if (id == null || id < 0 || id >= values().length) {
            throw new IllegalArgumentException("Invalid TransactionType id: " + id);
        }
        return values()[id];
    }
}
