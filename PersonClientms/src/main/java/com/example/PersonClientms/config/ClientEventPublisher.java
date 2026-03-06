package com.example.PersonClientms.config;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import com.example.PersonClientms.dto.ClientResponseDTO;

@Component
public class ClientEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public ClientEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishClientEvent(ClientResponseDTO clientDTO) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.CLIENT_QUEUE, clientDTO);
    }
}