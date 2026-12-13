package com.codingmart.ecommerce.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ProductRequest(@NotBlank
        String name, String description, @DecimalMin("0.01")
        BigDecimal price, @Min(0)
        Integer stock, Long categoryId) {}
