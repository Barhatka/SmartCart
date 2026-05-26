package ru.student.smartcart.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.student.smartcart.dto.ReviewRequest;
import ru.student.smartcart.entity.Review;
import ru.student.smartcart.service.ReviewService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService service;

    @GetMapping("/api/products/{productId}/reviews")
    public List<Review> byProduct(@PathVariable Long productId) {
        return service.findByProduct(productId);
    }

    @PostMapping("/api/reviews")
    public Review create(Authentication authentication, @RequestBody ReviewRequest request) {
        return service.create(authentication.getName(), request);
    }

    @PutMapping("/api/reviews/{id}")
    public Review update(@PathVariable Long id, @RequestBody ReviewRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/api/reviews/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
