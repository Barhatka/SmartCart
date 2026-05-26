package ru.student.smartcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.smartcart.entity.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserUsername(String username);
}
