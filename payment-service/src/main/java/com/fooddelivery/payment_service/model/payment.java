package com.fooddelivery.payment_service.model;

import jakarta.persistence.*;

import lombok.Data;

@Data
@Entity
@Table(name = "payments")
public class payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private Long userId;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

}
