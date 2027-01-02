package com.shopnest.api.controller;

import com.shopnest.api.dto.OrderResponse;
import com.shopnest.api.dto.PaymentRequest;
import com.shopnest.api.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(Authentication authentication) {
        return new ResponseEntity<>(
                orderService.createOrderFromCart(authentication.getName()),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getMyOrders(Authentication authentication) {
        return ResponseEntity.ok(orderService.getMyOrders(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(Authentication authentication,
                                                      @PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(authentication.getName(), id));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(Authentication authentication,
                                                     @PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelOrder(authentication.getName(), id));
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<OrderResponse> payOrder(Authentication authentication,
                                                  @PathVariable Long id,
                                                  @Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(orderService.payForOrder(authentication.getName(), id, request));
    }
}