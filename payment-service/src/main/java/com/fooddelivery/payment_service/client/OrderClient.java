package com.fooddelivery.payment_service.client;

import com.fooddelivery.payment_service.dto.OrderResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/api/orders/{id}")
    OrderResponseDTO getOrderById(@PathVariable Long id);

    @PutMapping("/api/orders/{id}/status")
    OrderResponseDTO updateOrderStatus(@PathVariable Long id,
            @RequestParam String status);
}