package src.main.java.com.smartdelivery.delivery_service.model.dto.events;

import lombok.Builder;
import lombok.Data;
import src.main.java.com.smartdelivery.delivery_service.model.DeliveryStatus;

import java.time.Instant;

@Data
@Builder
public class DeliveryAssignedEvent {
    private Long deliveryId;
    private Long orderId;
    private Long courierId;
    private DeliveryStatus status;
    private Instant assignedAt;
}
