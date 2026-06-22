package com.queueless.repository;

import com.queueless.entity.Order;
import com.queueless.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    long countByStatus(OrderStatus status);
    long countByTokenNumberLessThanAndStatusIn(
        Integer tokenNumber,
        java.util.List<com.queueless.entity.OrderStatus> statuses
);
}