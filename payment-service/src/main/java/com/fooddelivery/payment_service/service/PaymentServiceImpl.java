package com.fooddelivery.payment_service.service;

import com.fooddelivery.payment_service.client.OrderClient;
import com.fooddelivery.payment_service.dto.*;
import com.fooddelivery.payment_service.model.payment;
import com.fooddelivery.payment_service.model.PaymentStatus;
import com.fooddelivery.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    @Override
    public PaymentResponseDTO processPayment(PaymentRequestDTO requestDTO) {

        // Step 1 - Verify order exists via Feign
        OrderResponseDTO order = orderClient.getOrderById(requestDTO.getOrderId());
        if (order == null) {
            throw new RuntimeException("Order not found with id: " + requestDTO.getOrderId());
        }

        // Step 2 - Verify order belongs to user
        if (!order.getUserId().equals(requestDTO.getUserId())) {
            throw new RuntimeException("Order does not belong to this user");
        }

        // Step 3 - Create payment
        payment payment = new payment();
        payment.setOrderId(requestDTO.getOrderId());
        payment.setUserId(requestDTO.getUserId());
        payment.setAmount(order.getTotalPrice());
        payment.setPaymentMethod(requestDTO.getPaymentMethod());
        payment.setStatus(PaymentStatus.SUCCESS);

        payment saved = paymentRepository.save(payment);

        // Step 4 - Update order status to CONFIRMED via Feign
        orderClient.updateOrderStatus(requestDTO.getOrderId(), "CONFIRMED");

        return mapToResponseDTO(saved);
    }

    @Override
    public PaymentResponseDTO getPaymentById(Long id) {
        payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        return mapToResponseDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO> getPaymentsByUserId(Long userId) {
        return paymentRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentResponseDTO refundPayment(Long id) {
        payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        if (payment.getStatus() != PaymentStatus.SUCCESS) {
            throw new RuntimeException("Only successful payments can be refunded");
        }

        payment.setStatus(PaymentStatus.REFUNDED);
        payment saved = paymentRepository.save(payment);

        // Update order status to CANCELLED
        orderClient.updateOrderStatus(payment.getOrderId(), "CANCELLED");

        return mapToResponseDTO(saved);
    }

    private PaymentResponseDTO mapToResponseDTO(payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setOrderId(payment.getOrderId());
        dto.setUserId(payment.getUserId());
        dto.setAmount(payment.getAmount());
        dto.setStatus(payment.getStatus());
        dto.setPaymentMethod(payment.getPaymentMethod());
        return dto;
    }
}