package com.fooddelivery.restaurant_service.dto;

import lombok.Data;

@Data
public class MenuItemResponseDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private boolean isAvailable;
    private Long restaurantId;
}