package com.pe.yape.codechallenge.infrastructure.adapter.output.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pe.yape.codechallenge.domain.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.kafka.sender.KafkaSender;
import reactor.kafka.sender.SenderResult;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KafkaEventPublisherTest {

    @Mock
    private KafkaSender<String, String> kafkaSender;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private KafkaEventPublisher kafkaEventPublisher;

    @Test
    void publishTransactionCreated_shouldSendEvent() throws Exception {
        Transaction transaction = new Transaction();
        transaction.setTransactionExternalId(UUID.randomUUID().toString());
        String jsonPayload = "{\"transactionExternalId\":\"" + transaction.getTransactionExternalId() + "\"}";

        when(objectMapper.writeValueAsString(transaction)).thenReturn(jsonPayload);

         SenderResult<Integer> senderResult = new MockSenderResult();
        when(kafkaSender.send(any(Mono.class))).thenReturn(Flux.just(senderResult));

        StepVerifier.create(kafkaEventPublisher.publishTransactionCreated(transaction))
                .verifyComplete();
    }

     private static class MockSenderResult implements SenderResult<Integer> {
        @Override
        public org.apache.kafka.clients.producer.RecordMetadata recordMetadata() {
            return null;
        }

        @Override
        public Exception exception() {
            return null;
        }

        @Override
        public Integer correlationMetadata() {
            return 1;
        }
    }
}
