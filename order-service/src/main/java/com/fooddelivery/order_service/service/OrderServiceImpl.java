package com.fooddelivery.order_service.service;

import com.fooddelivery.order_service.client.RestaurantClient;
import com.fooddelivery.order_service.client.UserClient;
import com.fooddelivery.order_service.dto.*;
import com.fooddelivery.order_service.model.Order;
import com.fooddelivery.order_service.model.OrderStatus;
import com.fooddelivery.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final RestaurantClient restaurantClient;

    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO requestDTO) {

        // Step 1 - Verify user exists via Feign
        UserResponseDTO user = userClient.getUserById(requestDTO.getUserId());
        if (user == null) {
            throw new RuntimeException("User not found with id: " + requestDTO.getUserId());
        }

        // Step 2 - Verify menu item exists and get price via Feign
        MenuItemResponseDTO menuItem = restaurantClient.getMenuItemById(requestDTO.getMenuItemId());
        if (menuItem == null) {
            throw new RuntimeException("Menu item not found with id: " + requestDTO.getMenuItemId());
        }

        // Step 3 - Calculate total price
        Double totalPrice = menuItem.getPrice() * requestDTO.getQuantity();

        // Step 4 - Create and save order
        Order order = new Order();
        order.setUserId(requestDTO.getUserId());
        order.setRestaurantId(requestDTO.getRestaurantId());
        order.setMenuItemId(requestDTO.getMenuItemId());
        order.setQuantity(requestDTO.getQuantity());
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.PENDING);

        Order saved = orderRepository.save(order);
        return mapToResponseDTO(saved);
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return mapToResponseDTO(order);
    }

    @Override
    public List<OrderResponseDTO> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponseDTO updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        return mapToResponseDTO(orderRepository.save(order));
    }

    private OrderResponseDTO mapToResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUserId());
        dto.setRestaurantId(order.getRestaurantId());
        dto.setMenuItemId(order.getMenuItemId());
        dto.setQuantity(order.getQuantity());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus());
        return dto;
    }
}