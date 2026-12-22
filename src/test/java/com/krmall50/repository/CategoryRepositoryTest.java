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
    }
    @Test
    void findTest(){
        Long catId = categoryRepository.save(category);

        Category foundCat = categoryRepository.find(catId);

        assertEquals(catId, foundCat.getId());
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
   }

   Category createCategory(){
       Category category = new Category();
       category.setName("test1");
       return category;
   }
    @Test
    void findAllTest(){
        Long id = categoryRepository.save(category);
        System.out.println("save: " + id);
        Category id1 = categoryRepository.find(id);
        System.out.println("Found: " + id1.getId());

        assertEquals(1, categoryRepository.findAll().size());
    }
}