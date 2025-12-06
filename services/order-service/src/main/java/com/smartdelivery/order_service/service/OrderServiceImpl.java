package com.smartdelivery.order_service.service;

import com.smartdelivery.order_service.model.Order;
import com.smartdelivery.order_service.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;


import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final String ORDER_TOPIC = "order-created";

    @Override
    public Order createOrder(Order order) {
        return null;
    }

    @Override
    public Order getOrderById(Long id) {
        return null;
    }

    @Override
    public List<Order> getAllOrders() {
        return List.of();
    }

    @Override
    public Order updateOrder(Long id, Order updatedOrder) {
        return null;
    }

    @Override
    public void deleteOrder(Long id) {

    }
}
