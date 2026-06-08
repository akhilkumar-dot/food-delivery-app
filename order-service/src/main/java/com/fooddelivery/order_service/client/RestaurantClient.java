package com.fooddelivery.order_service.client;

import com.fooddelivery.order_service.dto.MenuItemResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    @GetMapping("/api/restaurants/menu/{id}")
    MenuItemResponseDTO getMenuItemById(@PathVariable("id") Long id);
}