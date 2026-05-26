package ru.student.smartcart.dto;

import ru.student.smartcart.model.PaymentMethod;

public record CreatePaymentRequest(Long orderId, PaymentMethod paymentMethod) {
}
