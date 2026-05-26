package ru.student.smartcart.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.student.smartcart.dto.CreatePaymentRequest;
import ru.student.smartcart.entity.Payment;
import ru.student.smartcart.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;

    @PostMapping
    public Payment pay(Authentication authentication, @RequestBody CreatePaymentRequest request) {
        boolean admin = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
        return service.pay(authentication.getName(), admin, request);
    }
}
