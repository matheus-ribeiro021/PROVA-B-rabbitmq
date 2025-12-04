package com.projetoB.matheus.ladoBMatheus;


import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${fila.nome}")
    private String nomeFila;

    @Bean
    public Queue fila() {
        return new Queue(nomeFila, true);
    }
}