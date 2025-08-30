package com.ace.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderNotification {
private String orderId;
    private String userId;
    private String productName;
    private int quantity;
    private double price;
    private String orderStatus;
}
