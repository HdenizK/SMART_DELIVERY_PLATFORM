package src.main.java.com.smartdelivery.delivery_service.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name= "deliveries")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private Long courierId;


    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    private Instant assignedAt;
    private Instant completedAt;
}
