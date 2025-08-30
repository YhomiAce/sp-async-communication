package com.ace.order_service.controllers;

import com.ace.order_service.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/completed")
    public ResponseEntity<String> orderCompleted() {
        orderService.processOrderNotification();
        return ResponseEntity.ok("Order completed");
    }
}
