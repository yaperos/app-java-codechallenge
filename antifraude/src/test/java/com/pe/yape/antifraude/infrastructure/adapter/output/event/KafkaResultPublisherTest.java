package com.pe.yape.antifraude.infrastructure.adapter.output.event;

import com.pe.yape.antifraude.domain.model.ValidationStatus;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.ArgumentMatchers;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.kafka.sender.KafkaSender;
import reactor.kafka.sender.SenderRecord;
import reactor.kafka.sender.SenderResult;
import org.reactivestreams.Publisher;
import reactor.test.StepVerifier;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;
import java.util.UUID;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class KafkaResultPublisherTest {

    @Mock
    private KafkaSender<String, String> kafkaSender;

    @Mock
    private SenderResult<Integer> senderResult;

    @InjectMocks
    private KafkaResultPublisher kafkaResultPublisher;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private UUID transactionId;
    private final String topic = "transaction-validation-result";

    @BeforeEach
    void setUp() {
        transactionId = UUID.randomUUID();
        kafkaResultPublisher = new KafkaResultPublisher(kafkaSender, objectMapper);


    }
    @Test
    void sendResult_WithApprovedStatus_ShouldSendCorrectMessage() {
        when(kafkaSender.send(any(Publisher.class))).thenReturn(Flux.just(senderResult));

        StepVerifier.create(kafkaResultPublisher.sendResult(transactionId, ValidationStatus.APPROVED))
                .verifyComplete();

        verify(kafkaSender).send(any(Publisher.class));
    }

    @Test
    void sendResult_WhenKafkaFails_ShouldPropagateError() {
        when(kafkaSender.send(any(Publisher.class))).thenReturn(Flux.error(new RuntimeException("Kafka error")));

        StepVerifier.create(kafkaResultPublisher.sendResult(transactionId, ValidationStatus.APPROVED))
                .expectError(RuntimeException.class)
                .verify();
    }


    @Test
    void sendResult_WithRejectedStatus_ShouldSendCorrectMessage() {
        when(kafkaSender.send(any(Publisher.class))).thenReturn(Flux.just(senderResult));

        StepVerifier.create(kafkaResultPublisher.sendResult(transactionId, ValidationStatus.REJECTED))
                .verifyComplete();

        verify(kafkaSender).send(any(Publisher.class));
    }



    @Test
    void sendResult_WithNullTransactionId_ShouldFail() {
        StepVerifier.create(kafkaResultPublisher.sendResult(null, ValidationStatus.APPROVED))
                .expectError(NullPointerException.class)
                .verify();
    }

    @Test
    void sendResult_WithNullStatus_ShouldFail() {
        StepVerifier.create(kafkaResultPublisher.sendResult(transactionId, null))
                .expectError(NullPointerException.class)
                .verify();
    }



}
