package com.example.payment.infrastructure.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.example.payment.domain.event.TransferCompletedEvent;

@Component
public class TransferEventListener {

    private final RabbitTemplate rabbitTemplate;

    public TransferEventListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @EventListener
    public void handleTransferCreatedEvent(TransferCompletedEvent event) {
        // Handle the event, e.g., log it, update a cache, etc.
        System.out.println("Transfer completed: " + event.getTransfer().getId());
        // Send a message to RabbitMQ
        rabbitTemplate.convertAndSend(RabbitMQConfig.TRANSFER_QUEUE, event.getTransfer());
    }
    
}
