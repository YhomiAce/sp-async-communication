package com.ace.order_service.service;

import com.ace.event.OrderNotification;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class OrderService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTemplate<String, OrderNotification> kafkaTemplateOrderEmail;

    @Scheduled(fixedRate = 10000)
    public void processOrder() {
        String orderId = UUID.randomUUID().toString();
        log.info("Processing order with ID: " + orderId);
        kafkaTemplate.send("order_placed", orderId);
        String message =String.format("Message sent to %s topic with orderID: %s", "order_placed", orderId);
        log.info(message);
        processOrderNotification();
    }

    public void processOrderNotification() {
        String orderId = UUID.randomUUID().toString();
        log.info("Processing order notification for order with ID: {}", orderId);
        final OrderNotification orderNotification = OrderNotification.builder()
                .orderId(orderId)
                .orderStatus("COMPLETED")
                .price(200.99)
                .productName("Product Iphone")
                .quantity(2)
                .userId("test@order.com")
                .build();
        kafkaTemplateOrderEmail.send("order-completed", orderNotification);
        log.info("Order Completed Message Sent to kafka topic {} with orderId: {}", "order-completed", orderId);
    }
}
