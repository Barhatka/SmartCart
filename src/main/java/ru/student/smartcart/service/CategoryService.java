package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.student.smartcart.dto.CategoryRequest;
import ru.student.smartcart.entity.Category;
import ru.student.smartcart.exception.NotFoundException;
import ru.student.smartcart.repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repository;

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
    }

    public Category create(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        return repository.save(category);
    }

    public Category update(Long id, CategoryRequest request) {
        Category category = findById(id);
        category.setName(request.name());
        category.setDescription(request.description());
        return repository.save(category);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
