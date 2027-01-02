package com.shopnest.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {
    @NotBlank(message = "Status is required")
    private String status; // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
}