package com.smartdelivery.delivery_service.model.dto;

import lombok.Data;

@Data
public class CreateDeliveryRequest {
    private Long orderId;
    private String pickupAddress;
    private String deliveryAddress;
    private Long customerId;
}
