package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;


@SpringJUnitConfig(TestApplicationContextConfig.class)
@Transactional
class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ApplicationContext context;
    private Category category;

    @BeforeEach
    void setUp(){
        category = createCategory();
    }

    @Test
    void saveTest(){
        Long catId = categoryRepository.save(category);

        assertNotNull(catId);
        assertEquals(catId, category.getId());
    }
    @Test
    void findTest(){
        Long catId = categoryRepository.save(category);

        Category foundCat = categoryRepository.find(catId);

        assertEquals(catId, foundCat.getId());
        assertEquals("test1", foundCat.getName());
    }
    @Test
    void removeTest(){
        Long savedId = categoryRepository.save(category);
        Long removedId = categoryRepository.remove(category);

        assertEquals(savedId, removedId);
    }
    @Test
    void updateTest(){
        Long savedId = categoryRepository.save(category);
        category.setDescription("test");
        Long updatedId = categoryRepository.update(category);

        assertEquals(savedId, updatedId);
        assertEquals("test", category.getDescription());
   }

   Category createCategory(){
       Category category = new Category();
       category.setName("test1");
       return category;
   }
    @Test
    void findAllTest(){
        categoryRepository.save(category);
        assertEquals(1, categoryRepository.findAll().size());
    }
}