package ru.student.smartcart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.student.smartcart.dto.ProductRequest;
import ru.student.smartcart.entity.Category;
import ru.student.smartcart.entity.Product;
import ru.student.smartcart.repository.ProductRepository;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private ProductService productService;

    @Test
    void createAttachesCategory() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Laptops");
        when(categoryService.findById(1L)).thenReturn(category);
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Product result = productService.create(new ProductRequest(
                "ThinkPad", "Business laptop", BigDecimal.valueOf(100000), 3, null, "Lenovo", 1L
        ));

        assertThat(result.getName()).isEqualTo("ThinkPad");
        assertThat(result.getCategory().getName()).isEqualTo("Laptops");
    }
}
