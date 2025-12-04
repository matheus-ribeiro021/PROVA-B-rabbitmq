package com.projetoB.matheus.ladoBMatheus;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Saudacao {

    private final RabbitTemplate rabbitTemplate;

    @Value("${fila.nome}")
    private String fila;

    public Saudacao(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "${fila.nome}")
    public void receberMensagem(String nome) {
        System.out.println("Nome recebido: " + nome);

        String resposta = "Olá, " + nome + "!";

        rabbitTemplate.convertAndSend(fila + ".resposta", resposta);

        System.out.println("Resposta enviada: " + resposta);
    }
}