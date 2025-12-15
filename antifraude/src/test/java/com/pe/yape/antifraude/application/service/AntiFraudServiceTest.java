package com.pe.yape.antifraude.application.service;

import com.pe.yape.antifraude.domain.model.ValidationStatus;
import com.pe.yape.antifraude.domain.port.output.ValidationResultPublisherPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AntiFraudServiceTest {

    @Mock
    private ValidationResultPublisherPort publisher;

    @InjectMocks
    private AntiFraudService antiFraudService;

    private UUID transactionId;

    @BeforeEach
    void setUp() {
        transactionId = UUID.randomUUID();
    }

    @Test
    void validate_WhenAmountWithinLimit_ShouldApprove() {
        BigDecimal amount = new BigDecimal("999.99");
        when(publisher.sendResult(any(UUID.class), eq(ValidationStatus.APPROVED)))
                .thenReturn(Mono.empty());

        StepVerifier.create(antiFraudService.validate(transactionId, amount))
                .verifyComplete();

        verify(publisher).sendResult(transactionId, ValidationStatus.APPROVED);
    }

    @Test
    void validate_WhenAmountExceedsLimit_ShouldReject() {
        BigDecimal amount = new BigDecimal("1001.00");
        when(publisher.sendResult(any(UUID.class), eq(ValidationStatus.REJECTED)))
                .thenReturn(Mono.empty());

        StepVerifier.create(antiFraudService.validate(transactionId, amount))
                .verifyComplete();

        verify(publisher).sendResult(transactionId, ValidationStatus.REJECTED);
    }

    @Test
    void validate_WhenPublisherFails_ShouldPropagateError() {
        BigDecimal amount = new BigDecimal("500.00");
        when(publisher.sendResult(any(UUID.class), any()))
                .thenReturn(Mono.error(new RuntimeException("Publishing failed")));

        StepVerifier.create(antiFraudService.validate(transactionId, amount))
                .expectError(RuntimeException.class)
                .verify();
    }
}
