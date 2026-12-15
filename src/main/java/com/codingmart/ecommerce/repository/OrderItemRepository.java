package com.codingmart.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingmart.ecommerce.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> 
{
	}
