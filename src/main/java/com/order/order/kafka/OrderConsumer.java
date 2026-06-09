package com.order.order.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.order.order.models.OrderCreatedEvent;

@Component
public class OrderConsumer {
    
    @KafkaListener(
        topics = "order-created",
        groupId = "inventory-group"
    )
    public void consume(OrderCreatedEvent event) {
        System.out.println("Received the order: " + event.orderId());
    }
}
