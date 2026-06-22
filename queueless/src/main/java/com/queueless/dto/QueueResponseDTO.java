package com.queueless.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class QueueResponseDTO {

    private Integer tokenNumber;
    private long queuePosition;
    private Integer estimatedWaitTime;
}