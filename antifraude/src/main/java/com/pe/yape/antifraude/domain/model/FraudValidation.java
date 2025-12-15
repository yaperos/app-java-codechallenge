package com.pe.yape.antifraude.domain.model;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class FraudValidation {
    private UUID id;
    private UUID transactionId;
    private ValidationStatus result;
    private String reason;
    private LocalDateTime checkedAt;

    public static FraudValidation analyze(UUID transactionId, BigDecimal value) {
        FraudValidation check = new FraudValidation();
        check.id = UUID.randomUUID();
        check.transactionId = transactionId;
        check.checkedAt = LocalDateTime.now();

        if (value.compareTo(BigDecimal.valueOf(1000)) > 0) {
            check.result = ValidationStatus.REJECTED;
            check.reason = "Value exceeds limit of 1000";
        } else {
            check.result = ValidationStatus.APPROVED;
            check.reason = "Value within limits";
        }

        return check;
    }

    private FraudValidation() {}

    public FraudValidation(UUID id, UUID txId, ValidationStatus res, String reason, LocalDateTime date) {
        this.id = id;
        this.transactionId = txId;
        this.result = res;
        this.reason = reason;
        this.checkedAt = date;
    }
}
