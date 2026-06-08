package com.fooddelivery.order_service.service;

import com.fooddelivery.order_service.dto.OrderRequestDTO;
import com.fooddelivery.order_service.dto.OrderResponseDTO;
import java.util.List;

public interface OrderService {

    OrderResponseDTO placeOrder(OrderRequestDTO requestDTO);

    OrderResponseDTO getOrderById(Long id);

    List<OrderResponseDTO> getOrdersByUserId(Long userId);

    OrderResponseDTO updateOrderStatus(Long id, String status);
}