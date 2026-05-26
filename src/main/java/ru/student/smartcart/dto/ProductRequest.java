package ru.student.smartcart.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity,
        String imageUrl,
        String brand,
        Long categoryId
) {
}
