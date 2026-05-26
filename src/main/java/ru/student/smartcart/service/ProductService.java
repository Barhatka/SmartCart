package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.student.smartcart.dto.ProductRequest;
import ru.student.smartcart.entity.Product;
import ru.student.smartcart.exception.NotFoundException;
import ru.student.smartcart.repository.ProductRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> findAll(Long categoryId) {
        return categoryId == null ? productRepository.findAll() : productRepository.findByCategoryId(categoryId);
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
    }

    public Product create(ProductRequest request) {
        Product product = new Product();
        fill(product, request);
        return productRepository.save(product);
    }

    public Product update(Long id, ProductRequest request) {
        Product product = findById(id);
        fill(product, request);
        product.setUpdatedAt(Instant.now());
        return productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.delete(findById(id));
    }

    private void fill(Product product, ProductRequest request) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        product.setImageUrl(request.imageUrl());
        product.setBrand(request.brand());
        product.setCategory(categoryService.findById(request.categoryId()));
    }
}
