package com.yape.financialtransaction.service.impl;

import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;
import com.yape.financialtransaction.exception.AppServerException;
import com.yape.financialtransaction.service.TransactionCacheService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionCacheServiceImpl implements TransactionCacheService {
    private final RedisTemplate<String, RetrieveTransactionResponseDto> redisTemplate;

    public TransactionCacheServiceImpl(RedisTemplate<String, RetrieveTransactionResponseDto> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Value("${app.redis.cache.ttl}")
    private Integer cacheExpirationSeconds;

    @Override
    public Optional<RetrieveTransactionResponseDto> getFromCache(UUID key) {
        try {
            return Optional.ofNullable(redisTemplate.opsForValue().get(key.toString()));
        } catch (Exception e) {
            throw new AppServerException(e);
        }
    }

    @Override
    public void saveToCache(UUID key, RetrieveTransactionResponseDto value) {
        try {
            redisTemplate.opsForValue().set(key.toString(), value, Duration.ofSeconds(cacheExpirationSeconds));
        } catch (Exception e) {
            throw new AppServerException(e);
        }
    }
}
