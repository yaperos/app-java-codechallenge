package com.yape.financialtransaction.configuration;

import com.yape.financialtransaction.controller.dto.RetrieveTransactionResponseDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfiguration {
    @Bean
    public RedisTemplate<String, RetrieveTransactionResponseDto> redisTemplate(
            RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, RetrieveTransactionResponseDto> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(redisConnectionFactory);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(new JacksonJsonRedisSerializer<>(RetrieveTransactionResponseDto.class));
        return redisTemplate;
    }
}
