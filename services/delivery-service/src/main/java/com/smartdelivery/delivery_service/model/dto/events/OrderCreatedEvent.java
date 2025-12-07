package src.main.java.com.smartdelivery.delivery_service.model.dto.events;

import lombok.Data;

import java.time.Instant;

@Data
public class OrderCreatedEvent {
    private Long orderId;
    private Long customerId;
    private String pickupAddress;
    private String deliveryAddress;
    private Instant createdAt;
}