package com.ace.notification_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ace.event.OrderNotification;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationService {

   @KafkaListener(topics = "order_placed", groupId = "notification-service")
   public void getOrderData(String orderId) {
    log.info("Received order id: {}", orderId);
   }

   @KafkaListener(topics = "order-completed", groupId = "notification-service")
   public void orderCompletedNotification(OrderNotification data) {
    log.info("Sending email for oder completed to userId {}", data.getUserId());
    log.info("Printing all order data: {}", data.toString());
   }

}
