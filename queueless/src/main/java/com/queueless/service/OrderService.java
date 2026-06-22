package com.queueless.service;

import com.queueless.dto.DashboardDTO;
import com.queueless.entity.Order;
import com.queueless.entity.OrderStatus;

import java.util.List;
import com.queueless.dto.QueueResponseDTO;

public interface OrderService {

    Order placeOrder(Order order);
    DashboardDTO getDashboardStats();

    List<Order> getAllOrders();
    Order updateOrderStatus(Long orderId, OrderStatus status);
    QueueResponseDTO getQueuePosition(Long orderId);
    void cancelOrder(Long id);
}