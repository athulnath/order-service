package com.order.order.controllers;

import java.util.UUID;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order.order.kafka.OrderProducer;
import com.order.order.models.OrderCreatedEvent;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;
    
    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String createOrder() {

        OrderCreatedEvent event = new OrderCreatedEvent(
            UUID.randomUUID().toString(),
            1L,
            100L,
            2
        );

        orderProducer.publish(event);

        return "Order published";
    }
}
