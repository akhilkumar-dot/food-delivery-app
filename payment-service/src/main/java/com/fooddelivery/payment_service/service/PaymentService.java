package com.fooddelivery.payment_service.service;

import com.fooddelivery.payment_service.dto.PaymentRequestDTO;
import com.fooddelivery.payment_service.dto.PaymentResponseDTO;
import java.util.List;

public interface PaymentService {
    PaymentResponseDTO processPayment(PaymentRequestDTO requestDTO);

    PaymentResponseDTO getPaymentById(Long id);

    List<PaymentResponseDTO> getPaymentsByUserId(Long userId);

    PaymentResponseDTO refundPayment(Long id);
}