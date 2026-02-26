package com.yape.financialtransaction.exception;

import com.yape.financialtransaction.controller.dto.ErrorResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final MessageError messageError;

    public GlobalExceptionHandler(MessageError messageError) {
        this.messageError = messageError;
    }

    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponseDto> handleValidationExceptions(Exception exception) {
        log.error(exception.getMessage(), exception);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponseDto(messageError.getRequestInvalid()));
    }

    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleTransactionNotFoundException(TransactionNotFoundException exception) {
        return  ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponseDto(messageError.getTransactionNotFound()));
    }

    @ExceptionHandler(AppServerException.class)
    public ResponseEntity<ErrorResponseDto> handleAppServerException(AppServerException exception) {
        return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponseDto(messageError.getInternalServerError()));
    }
}
