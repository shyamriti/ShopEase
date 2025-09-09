package com.shyamriti.shopease_backend.controller;

import com.shyamriti.shopease_backend.model.OrderModel;
import com.shyamriti.shopease_backend.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public ResponseEntity<OrderModel> placeOrder(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(orderService.placeOrder(email));
    }

    @GetMapping("/history")
    public ResponseEntity<List<OrderModel>> getOrderHistory(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(orderService.getOrderHistory(email));
    }
}
