package com.smartdelivery.order_service.model.dto;

import com.smartdelivery.order_service.model.OrderStatus;
import lombok.Data;

@Data
public class UpdateOrderRequest {
    private String pickupAddress;
    private String deliveryAddress;
    private OrderStatus status;
}
