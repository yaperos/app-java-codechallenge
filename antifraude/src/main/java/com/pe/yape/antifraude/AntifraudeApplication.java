package com.pe.yape.antifraude;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import static reactor.netty.http.HttpConnectionLiveness.log;

@SpringBootApplication
public class AntifraudeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AntifraudeApplication.class, args);
	}
}
