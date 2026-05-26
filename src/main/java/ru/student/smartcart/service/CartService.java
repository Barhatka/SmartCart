package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.smartcart.dto.AddCartItemRequest;
import ru.student.smartcart.entity.Cart;
import ru.student.smartcart.entity.CartItem;
import ru.student.smartcart.entity.Product;
import ru.student.smartcart.exception.BadRequestException;
import ru.student.smartcart.exception.NotFoundException;
import ru.student.smartcart.repository.CartItemRepository;
import ru.student.smartcart.repository.CartRepository;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductService productService;

    public Cart getByUsername(String username) {
        return cartRepository.findByUserUsername(username).orElseThrow(() -> new NotFoundException("Cart not found"));
    }

    @Transactional
    public Cart addItem(String username, AddCartItemRequest request) {
        Cart cart = getByUsername(username);
        Product product = productService.findById(request.productId());
        CartItem item = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId()).orElseGet(CartItem::new);
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity((item.getQuantity() == null ? 0 : item.getQuantity()) + request.quantity());
        cartItemRepository.save(item);
        cart.setUpdatedAt(Instant.now());
        return cartRepository.save(cart);
    }

    public Cart updateItem(String username, Long itemId, Integer quantity) {
        CartItem item = cartItemRepository.findById(itemId).orElseThrow(() -> new NotFoundException("Cart item not found"));
        checkOwner(username, item);
        item.setQuantity(quantity);
        cartItemRepository.save(item);
        return getByUsername(username);
    }

    public Cart removeItem(String username, Long itemId) {
        CartItem item = cartItemRepository.findById(itemId).orElseThrow(() -> new NotFoundException("Cart item not found"));
        checkOwner(username, item);
        cartItemRepository.delete(item);
        return getByUsername(username);
    }

    private void checkOwner(String username, CartItem item) {
        if (!item.getCart().getUser().getUsername().equals(username)) {
            throw new BadRequestException("Cart item belongs to another user");
        }
    }
}
