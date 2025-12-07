package com.smartdelivery.order_service.service;

import com.smartdelivery.order_service.model.Order;
import com.smartdelivery.order_service.model.OrderStatus;
import com.smartdelivery.order_service.model.dto.CreateOrderRequest;
import com.smartdelivery.order_service.model.dto.OrderResponse;
import com.smartdelivery.order_service.model.dto.UpdateOrderRequest;
import com.smartdelivery.order_service.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final String ORDER_TOPIC = "order-created";

    private OrderResponse mapToResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .pickupAddress(order.getPickupAddress())
                .deliveryAddress(order.getDeliveryAddress())
                .status(order.getStatus().name())
                .createdAt(String.valueOf(order.getCreatedAt()))
                .build();
    }

    @Override
    public OrderResponse createOrder(CreateOrderRequest dto) {
        Order order = Order.builder()
                .customerId(dto.getCustomerId())
                .pickupAddress(dto.getPickupAddress())
                .deliveryAddress(dto.getDeliveryAddress())
                .status(OrderStatus.CREATED)
                .createdAt(Instant.now())
                .build();

        Order savedToRepo = orderRepository.save(order);
        kafkaTemplate.send(ORDER_TOPIC, String.valueOf(order.getId()),order);
        return mapToResponse(savedToRepo);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return  mapToResponse(existing);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<OrderResponse> responses = new ArrayList<>();
        for (Order order : orderRepository.findAll()) {
            responses.add(mapToResponse(order));
        }
        return responses;
    }


    @Override
    public OrderResponse updateOrder(Long id, UpdateOrderRequest dto) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if(dto.getPickupAddress() != null)
            existing.setPickupAddress(dto.getPickupAddress());

        if(dto.getDeliveryAddress() != null)
            existing.setDeliveryAddress(dto.getDeliveryAddress());

        if(dto.getStatus() != null)
            existing.setStatus(dto.getStatus());

        existing.setUpdatedAt(Instant.now());

        Order saved = orderRepository.save(existing);

        return mapToResponse(saved);
    }


    @Override
    public void deleteOrder(Long id) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        orderRepository.delete(existing);
    }
}
