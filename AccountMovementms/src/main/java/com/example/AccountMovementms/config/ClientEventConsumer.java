package com.example.AccountMovementms.config;

import com.example.AccountMovementms.service.ClientInfoService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ClientEventConsumer {

    private final ClientInfoService clientInfoService;

    public ClientEventConsumer(ClientInfoService clientInfoService) {
        this.clientInfoService = clientInfoService;
    }

    @RabbitListener(queues = RabbitMQConfig.CLIENT_QUEUE)
    public void handleClientEvent(Map<String, Object> message) {
        clientInfoService.saveOrUpdate(message);
    }
}