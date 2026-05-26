package ru.student.smartcart.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.student.smartcart.dto.AddCartItemRequest;
import ru.student.smartcart.entity.Cart;
import ru.student.smartcart.service.CartService;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService service;

    @GetMapping
    public Cart get(Authentication authentication) {
        return service.getByUsername(authentication.getName());
    }

    @PostMapping("/items")
    public Cart add(Authentication authentication, @RequestBody AddCartItemRequest request) {
        return service.addItem(authentication.getName(), request);
    }

    @PutMapping("/items/{itemId}")
    public Cart update(Authentication authentication, @PathVariable Long itemId, @RequestParam Integer quantity) {
        return service.updateItem(authentication.getName(), itemId, quantity);
    }

    @DeleteMapping("/items/{itemId}")
    public Cart remove(Authentication authentication, @PathVariable Long itemId) {
        return service.removeItem(authentication.getName(), itemId);
    }
}
