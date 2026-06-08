package com.fooddelivery.restaurant_service.service;

import com.fooddelivery.restaurant_service.dto.*;
import java.util.List;

public interface RestaurantService {

    RestaurantResponseDTO addRestaurant(RestaurantRequestDTO requestDTO);

    RestaurantResponseDTO getRestaurantById(Long id);

    List<RestaurantResponseDTO> getAllRestaurants();

    void deleteRestaurant(Long id);

    MenuItemResponseDTO addMenuItem(MenuItemRequestDTO requestDTO);

    List<MenuItemResponseDTO> getMenuByRestaurantId(Long restaurantId);

    void deleteMenuItem(Long id);

    MenuItemResponseDTO getMenuItemById(Long id);
}