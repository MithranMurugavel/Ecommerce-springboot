package com.codingmart.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartRequest(@NotNull Long userId, @NotNull Long productId, @Min(1) Integer quantity) {
}