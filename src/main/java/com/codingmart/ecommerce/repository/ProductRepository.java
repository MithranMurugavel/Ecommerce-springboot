package com.codingmart.ecommerce.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.codingmart.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{
	 
	Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
	 
}
