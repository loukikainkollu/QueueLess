package com.queueless.service.impl;

import com.queueless.dto.DashboardDTO;
import com.queueless.entity.Order;
import com.queueless.entity.OrderStatus;
import com.queueless.repository.OrderRepository;
import com.queueless.service.OrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import com.queueless.exception.ResourceNotFoundException;
import com.queueless.dto.QueueResponseDTO;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order placeOrder(Order order) {

        long pendingOrders =
                orderRepository.countByStatus(OrderStatus.RECEIVED)
              + orderRepository.countByStatus(OrderStatus.PREPARING);

        int estimatedTime =
                (int) pendingOrders * order.getMenuItem().getPrepTime();

        order.setEstimatedWaitTime(estimatedTime);

        order.setOrderedTime(LocalDateTime.now());

        order.setStatus(OrderStatus.RECEIVED);

        order.setTokenNumber((int) (pendingOrders + 1));

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    @Override
public Order updateOrderStatus(Long orderId, OrderStatus status) {

    Optional<Order> optionalOrder = orderRepository.findById(orderId);

    if (optionalOrder.isPresent()) {

        Order order = optionalOrder.get();

        order.setStatus(status);

        return orderRepository.save(order);
    }

    throw new ResourceNotFoundException(
        "Order not found with id: " + orderId);
    }
    @Override
public DashboardDTO getDashboardStats() {

    long totalOrders = orderRepository.count();

    long pendingOrders =
            orderRepository.countByStatus(OrderStatus.RECEIVED)
          + orderRepository.countByStatus(OrderStatus.PREPARING);

    long completedOrders =
            orderRepository.countByStatus(OrderStatus.COMPLETED);

    return new DashboardDTO(
            totalOrders,
            pendingOrders,
            completedOrders
    );
}
@Override
public QueueResponseDTO getQueuePosition(Long orderId) {

    Order order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Order not found with id: " + orderId));

    long peopleAhead =
            orderRepository.countByTokenNumberLessThanAndStatusIn(
                    order.getTokenNumber(),
                    List.of(
                            OrderStatus.RECEIVED,
                            OrderStatus.PREPARING
                    )
            );

    return new QueueResponseDTO(
            order.getTokenNumber(),
            peopleAhead,
            order.getEstimatedWaitTime()
    );
}
@Override
public void cancelOrder(Long id) {

    Order order = orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

    orderRepository.delete(order);
}
}