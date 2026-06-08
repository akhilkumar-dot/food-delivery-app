package com.fooddelivery.order_service.dto;

import com.fooddelivery.order_service.model.OrderStatus;
import lombok.Data;

@Data
public class OrderResponseDTO {
    private Long id;
    private Long userId;
    private Long restaurantId;
    private Long menuItemId;
    private Integer quantity;
    private Double totalPrice;
    private OrderStatus status;
}