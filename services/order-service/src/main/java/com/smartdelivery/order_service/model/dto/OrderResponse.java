package com.smartdelivery.order_service.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderResponse {
    private Long id;
    private Long customerId;
    private String pickupAddress;
    private String deliveryAddress;
    private String status;
    private String createdAt;
}
