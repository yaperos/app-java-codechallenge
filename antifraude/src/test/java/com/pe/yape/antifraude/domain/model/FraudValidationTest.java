package com.pe.yape.antifraude.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class FraudValidationTest {

    private static Stream<Arguments> provideAmountsForValidation() {
        return Stream.of(
            Arguments.of(new BigDecimal("999.99"), ValidationStatus.APPROVED, "Value within limits"),
            Arguments.of(new BigDecimal("1000.00"), ValidationStatus.APPROVED, "Value within limits"),
            Arguments.of(new BigDecimal("1000.01"), ValidationStatus.REJECTED, "Value exceeds limit of 1000"),
            Arguments.of(new BigDecimal("5000.00"), ValidationStatus.REJECTED, "Value exceeds limit of 1000")
        );
    }

    @ParameterizedTest
    @MethodSource("provideAmountsForValidation")
    void analyze_ShouldReturnCorrectValidationResult(BigDecimal amount, ValidationStatus expectedStatus, String expectedReason) {
        UUID transactionId = UUID.randomUUID();

        FraudValidation result = FraudValidation.analyze(transactionId, amount);

        assertNotNull(result.getId());
        assertEquals(transactionId, result.getTransactionId());
        assertEquals(expectedStatus, result.getResult());
        assertEquals(expectedReason, result.getReason());
        assertNotNull(result.getCheckedAt());
        assertTrue(result.getCheckedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    void constructor_ShouldSetAllFields() {
        UUID id = UUID.randomUUID();
        UUID transactionId = UUID.randomUUID();
        ValidationStatus status = ValidationStatus.APPROVED;
        String reason = "Test reason";
        LocalDateTime now = LocalDateTime.now();

        FraudValidation validation = new FraudValidation(id, transactionId, status, reason, now);

        assertEquals(id, validation.getId());
        assertEquals(transactionId, validation.getTransactionId());
        assertEquals(status, validation.getResult());
        assertEquals(reason, validation.getReason());
        assertEquals(now, validation.getCheckedAt());
    }

    @Test
    void analyze_ShouldGenerateDifferentIdsForMultipleCalls() {
        UUID transactionId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("100");

        FraudValidation first = FraudValidation.analyze(transactionId, amount);
        FraudValidation second = FraudValidation.analyze(transactionId, amount);

        assertNotEquals(first.getId(), second.getId());
        assertEquals(transactionId, first.getTransactionId());
        assertEquals(transactionId, second.getTransactionId());
    }
}
