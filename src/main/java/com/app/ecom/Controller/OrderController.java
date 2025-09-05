package com.app.ecom.Controller;

import com.app.ecom.Dtos.OrderResponse;
import com.app.ecom.Services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Optional<OrderResponse>> createOrder(@RequestHeader("X-User-ID") String userId){
        Optional<OrderResponse> order = orderService.createOrder(userId);
        return orderService.createOrder(userId).isPresent() ? ResponseEntity.status(HttpStatus.CREATED).body(order) : ResponseEntity.notFound().build();

    }
}
