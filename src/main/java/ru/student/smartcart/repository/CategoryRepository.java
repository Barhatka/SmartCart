package ru.student.smartcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.smartcart.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
