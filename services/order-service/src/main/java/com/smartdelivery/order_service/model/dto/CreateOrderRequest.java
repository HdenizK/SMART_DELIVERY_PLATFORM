package com.smartdelivery.order_service.model.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private Long customerId;
    private String pickupAddress;
    private String deliveryAddress;
}