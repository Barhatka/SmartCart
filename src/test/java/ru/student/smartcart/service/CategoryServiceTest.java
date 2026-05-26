package ru.student.smartcart.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.student.smartcart.dto.CategoryRequest;
import ru.student.smartcart.entity.Category;
import ru.student.smartcart.repository.CategoryRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    @Mock
    private CategoryRepository repository;

    @InjectMocks
    private CategoryService service;

    @Test
    void createSavesCategory() {
        when(repository.save(any(Category.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Category result = service.create(new CategoryRequest("Phones", "Mobile devices"));

        assertThat(result.getName()).isEqualTo("Phones");
        assertThat(result.getDescription()).isEqualTo("Mobile devices");
    }
}
