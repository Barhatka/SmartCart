package ru.student.smartcart.dto;

public record AddCartItemRequest(Long productId, Integer quantity) {
}
