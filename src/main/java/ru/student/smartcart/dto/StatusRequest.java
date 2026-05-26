package ru.student.smartcart.dto;

import ru.student.smartcart.model.OrderStatus;

public record StatusRequest(OrderStatus status) {
}
