package com.shopnest.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotBlank(message = "Payment method is required")
    private String method; // e.g. "CARD", "UPI", "NETBANKING"

    // Mock: true = success, false = failure
    private Boolean simulateSuccess = true;
}