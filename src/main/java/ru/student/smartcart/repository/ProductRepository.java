package ru.student.smartcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.smartcart.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long categoryId);
}
