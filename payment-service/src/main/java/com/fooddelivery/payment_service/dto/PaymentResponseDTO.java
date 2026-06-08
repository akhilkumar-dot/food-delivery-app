package com.fooddelivery.payment_service.dto;

import com.fooddelivery.payment_service.model.PaymentStatus;
import com.fooddelivery.payment_service.model.PaymentMethod;
import lombok.Data;

@Data
public class PaymentResponseDTO {
    private Long id;
    private Long orderId;
    private Long userId;
    private Double amount;
    private PaymentStatus status;
    private PaymentMethod paymentMethod;

}
