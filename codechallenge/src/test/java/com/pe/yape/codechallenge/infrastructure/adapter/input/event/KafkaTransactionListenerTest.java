package com.pe.yape.codechallenge.infrastructure.adapter.input.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pe.yape.codechallenge.domain.model.TransactionStatus;
import com.pe.yape.codechallenge.domain.port.input.UpdateTransactionStatusUseCase;
import com.pe.yape.codechallenge.infrastructure.adapter.input.event.dto.ValidationResultDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaTransactionListenerTest {

    @Mock
    private UpdateTransactionStatusUseCase updateUseCase;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private KafkaTransactionListener kafkaTransactionListener;

    @Test
    void handleValidationResult_shouldUpdateStatus() throws Exception {
        ValidationResultDto resultDto = new ValidationResultDto();
        resultDto.setId(UUID.randomUUID().toString());
        resultDto.setStatus("APPROVED");

        String message = "{\"id\":\"" + resultDto.getId() + "\",\"status\":\"APPROVED\"}";

        when(objectMapper.readValue(message, ValidationResultDto.class)).thenReturn(resultDto);
        when(updateUseCase.updateStatus(anyString(), any(TransactionStatus.class))).thenReturn(Mono.empty());

        kafkaTransactionListener.handleValidationResult(message);

        verify(updateUseCase, times(1)).updateStatus(resultDto.getId(), TransactionStatus.APPROVED);
    }

    @Test
    void handleValidationResult_shouldLogError_whenMessageIsInvalid() throws Exception {
        String invalidMessage = "invalid json";

        when(objectMapper.readValue(invalidMessage, ValidationResultDto.class)).thenThrow(new com.fasterxml.jackson.core.JsonParseException(null, "test"));

        kafkaTransactionListener.handleValidationResult(invalidMessage);

        verify(updateUseCase, never()).updateStatus(anyString(), any(TransactionStatus.class));
    }

    @Test
    void handleValidationResult_shouldLogError_whenStatusIsInvalid() throws Exception {
        ValidationResultDto resultDto = new ValidationResultDto();
        resultDto.setId(UUID.randomUUID().toString());
        resultDto.setStatus("INVALID_STATUS");

        String message = "{\"id\":\"" + resultDto.getId() + "\",\"status\":\"INVALID_STATUS\"}";

        when(objectMapper.readValue(message, ValidationResultDto.class)).thenReturn(resultDto);

        kafkaTransactionListener.handleValidationResult(message);

        verify(updateUseCase, never()).updateStatus(anyString(), any(TransactionStatus.class));
    }
}
