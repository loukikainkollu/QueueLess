package com.queueless.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DashboardDTO {

    private long totalOrders;
    private long pendingOrders;
    private long completedOrders;
}