package ru.student.smartcart.dto;

public record ReviewRequest(Long productId, Integer rating, String text) {
}
