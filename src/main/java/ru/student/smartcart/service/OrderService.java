package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.smartcart.dto.CreateOrderRequest;
import ru.student.smartcart.entity.Cart;
import ru.student.smartcart.entity.Order;
import ru.student.smartcart.entity.OrderItem;
import ru.student.smartcart.exception.BadRequestException;
import ru.student.smartcart.exception.NotFoundException;
import ru.student.smartcart.model.OrderStatus;
import ru.student.smartcart.repository.CartItemRepository;
import ru.student.smartcart.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final CartItemRepository cartItemRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public List<Order> findMy(String username) {
        return orderRepository.findByUserUsername(username);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
    }

    public Order findByIdForUser(Long id, String username, boolean admin) {
        Order order = findById(id);
        if (!admin && !order.getUser().getUsername().equals(username)) {
            throw new BadRequestException("Order belongs to another user");
        }
        return order;
    }

    @Transactional
    public Order create(String username, CreateOrderRequest request) {
        Cart cart = cartService.getByUsername(username);
        if (cart.getItems().isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(cart.getUser());
        order.setDeliveryAddress(request.deliveryAddress());

        cart.getItems().forEach(cartItem -> {
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(cartItem.getProduct());
            item.setQuantity(cartItem.getQuantity());
            item.setPriceAtPurchase(cartItem.getProduct().getPrice());
            order.getItems().add(item);
        });

        BigDecimal total = order.getItems().stream()
                .map(item -> item.getPriceAtPurchase().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalPrice(total);
        Order saved = orderRepository.save(order);
        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();
        return saved;
    }

    public Order updateStatus(Long id, OrderStatus status) {
        Order order = findById(id);
        order.setStatus(status);
        order.setUpdatedAt(Instant.now());
        return orderRepository.save(order);
    }
}
