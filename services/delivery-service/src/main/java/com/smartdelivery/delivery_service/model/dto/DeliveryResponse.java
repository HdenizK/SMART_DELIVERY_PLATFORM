package com.smartdelivery.delivery_service.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryResponse {
    Long deliveryId;
    Long orderId;
    Long courierId;
    String status;         // CREATED, ASSIGNED, PICKED_UP, DELIVERING, COMPLETED
    String pickupAddress;
    String deliveryAddress;
    String createdAt;
    String updatedAt;
    String eta;            // optional for later

}
