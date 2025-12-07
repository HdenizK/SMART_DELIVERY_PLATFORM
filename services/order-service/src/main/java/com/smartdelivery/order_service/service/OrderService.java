package com.smartdelivery.order_service.service;

import com.smartdelivery.order_service.model.Order;
import com.smartdelivery.order_service.model.dto.CreateOrderRequest;
import com.smartdelivery.order_service.model.dto.OrderResponse;
import com.smartdelivery.order_service.model.dto.UpdateOrderRequest;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest dto);
    OrderResponse getOrderById(Long id);
    List<Order> getAllOrders();
    OrderResponse updateOrder(Long id, UpdateOrderRequest dto);
    void deleteOrder(Long id);
}