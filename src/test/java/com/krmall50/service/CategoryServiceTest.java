package com.krmall50.service;


import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.Category;
import com.krmall50.repository.CategoryRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void findTest(){
        Category category = new Category();
        category.setName("test");
        category.setId(1L);

        when(categoryRepository.find(1L)).thenReturn(category);

        Category result = categoryService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
    @Test
    void saveTest(){
        Category category = new Category();
        category.setName("test");

        when(categoryRepository.save(category)).thenReturn(1L);
        Long savedId = categoryService.save(category);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        Category category = new Category();
        category.setName("test");
        category.setId(1L);

        when(categoryRepository.remove(category)).thenReturn(1L);
        when(categoryRepository.find(1L)).thenReturn(category);
        Long removedId = categoryService.remove(category);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        Category category = new Category();
        category.setName("test");
        category.setId(1L);

        when(categoryRepository.update(category)).thenReturn(1L);
        when(categoryRepository.find(1L)).thenReturn(category);
        Long updatedId = categoryService.update(category);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(categoryRepository.findAll()).thenReturn(new ArrayList<Category>());
        List<Category> categories = categoryService.findAll();

        assertEquals(new ArrayList<Category>(), categories);
    }
}
