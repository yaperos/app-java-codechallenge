package com.yape.financialtransaction.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.errors")
public class MessageError {
    private String requestInvalid;
    private String transactionIdInvalid;
    private String transactionNotFound;
    private String internalServerError;
}
