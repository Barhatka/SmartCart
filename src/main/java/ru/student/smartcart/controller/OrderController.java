package ru.student.smartcart.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.student.smartcart.dto.CreateOrderRequest;
import ru.student.smartcart.dto.StatusRequest;
import ru.student.smartcart.entity.Order;
import ru.student.smartcart.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Order> all() {
        return service.findAll();
    }

    @GetMapping("/my")
    public List<Order> my(Authentication authentication) {
        return service.findMy(authentication.getName());
    }

    @GetMapping("/{id}")
    public Order one(@PathVariable Long id, Authentication authentication) {
        boolean admin = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
        return service.findByIdForUser(id, authentication.getName(), admin);
    }

    @PostMapping
    public Order create(Authentication authentication, @RequestBody CreateOrderRequest request) {
        return service.create(authentication.getName(), request);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Order updateStatus(@PathVariable Long id, @RequestBody StatusRequest request) {
        return service.updateStatus(id, request.status());
    }
}
