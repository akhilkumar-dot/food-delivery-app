package com.fooddelivery.restaurant_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class RestaurantResponseDTO {

    private Long id;
    private String name;
    private String address;
    private String phone;
    private String cuisineType;
    private boolean isOpen;
    private List<MenuItemResponseDTO> menuItems;
}