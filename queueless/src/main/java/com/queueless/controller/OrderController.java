package com.queueless.controller;

import com.queueless.dto.DashboardDTO;
import com.queueless.dto.QueueResponseDTO;
import com.queueless.entity.Order;
import com.queueless.service.OrderService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.queueless.entity.OrderStatus;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
    @PutMapping("/{id}/status")
 public Order updateOrderStatus(
        @PathVariable Long id,
        @RequestParam OrderStatus status) {

    return orderService.updateOrderStatus(id, status);
    }
    @GetMapping("/dashboard")
public DashboardDTO getDashboardStats() {
    return orderService.getDashboardStats();
}
@GetMapping("/{id}/queue")
public QueueResponseDTO getQueuePosition(
        @PathVariable Long id) {

    return orderService.getQueuePosition(id);
}
@DeleteMapping("/{id}")
public ResponseEntity<String> cancelOrder(@PathVariable Long id) {

    orderService.cancelOrder(id);

    return ResponseEntity.ok("Order Cancelled Successfully");
}
} 