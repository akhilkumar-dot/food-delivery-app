package com.fooddelivery.payment_service.repository;

import com.fooddelivery.payment_service.model.payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<payment, Long> {
    List<payment> findByUserId(Long UserId);

    List<payment> findByOrderId(Long OrderId);
}