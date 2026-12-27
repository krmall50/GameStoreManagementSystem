package com.krmall50.service;


import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringJUnitConfig(TestApplicationContextConfig.class)
@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepositoryMock;
    @Autowired
    private CategoryService categoryServiceRollback;
    @InjectMocks
    private CategoryService categoryService;
    private Category category;

    @BeforeEach
    void setUp(){
        category = createCategory();
    }

    Category createCategory(){
        Category category = new Category();
        category.setName("test");
        return category;
    }

    @Test
    void findTest(){
        category.setId(1L);

        when(categoryRepositoryMock.find(1L)).thenReturn(category);

        Category result = categoryService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
    @Test
    void saveTest(){
        when(categoryRepositoryMock.save(category)).thenReturn(1L);
        Long savedId = categoryService.save(category);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        category.setId(1L);

        when(categoryRepositoryMock.remove(category)).thenReturn(1L);
        when(categoryRepositoryMock.find(1L)).thenReturn(category);
        Long removedId = categoryService.remove(category);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        category.setId(1L);

        when(categoryRepositoryMock.update(category)).thenReturn(1L);
        when(categoryRepositoryMock.find(1L)).thenReturn(category);
        Long updatedId = categoryService.update(category);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(categoryRepositoryMock.findAll()).thenReturn(new ArrayList<Category>());
        List<Category> categories = categoryService.findAll();

        assertEquals(new ArrayList<Category>(), categories);
    }
    @Test
    void rollbackTest(){
        Long id = categoryServiceRollback.save(category);
        category.setName("updated");
        assertThrows(RuntimeException.class, () -> {
            categoryServiceRollback.updateRollbackTest(category);
        });
        Category category1 = categoryServiceRollback.find(id);

        assertNotNull(category1);
        assertEquals("test", category1.getName());

        categoryServiceRollback.remove(category1);
    }
}
