package com.fooddelivery.payment_service.dto;

import lombok.Data;

@Data
public class OrderResponseDTO {
    private Long id;
    private Long userId;
    private Long restaurantId;
    private Long menuItemId;
    private Integer quantity;
    private Double totalPrice;
    private String status;
}