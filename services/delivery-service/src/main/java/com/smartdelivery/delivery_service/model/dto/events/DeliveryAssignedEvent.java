package com.smartdelivery.delivery_service.model.dto.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import com.smartdelivery.delivery_service.model.DeliveryStatus;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAssignedEvent {
    private Long deliveryId;
    private Long orderId;
    private Long courierId;
    private DeliveryStatus status;
    private Instant assignedAt;
}
