package com.order.order.models;

public record OrderCreatedEvent(
    String orderId,
    Long customerId,
    Long productId,
    Integer quanity
) {};

