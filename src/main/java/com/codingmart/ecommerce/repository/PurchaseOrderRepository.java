package com.codingmart.ecommerce.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingmart.ecommerce.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<PurchaseOrder> findByIdAndUserId(Long id, Long userId);
}

