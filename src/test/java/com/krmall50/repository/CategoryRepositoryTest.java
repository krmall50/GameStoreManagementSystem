package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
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

    @Test
    void saveTest(){
        Category category = context.getBean(Category.class);
        category.setName("test");
        Long catId = categoryRepository.save(category);

        assertNotNull(catId);
    }
    @Test
    void findTest(){
        Category category = new Category();
        category.setName("test1");
        Long catId = categoryRepository.save(category);

        Category foundCat = categoryRepository.find(catId);

        assertEquals(catId, foundCat.getId());
    }
    @Test
    void removeTest(){
        Category category = new Category();
        category.setName("test1");
        Long savedId = categoryRepository.save(category);
        Long removedId = categoryRepository.remove(category);

        assertEquals(savedId, removedId);
    }
    @Test
    void updateTest(){
        Category category = new Category();
        category.setName("test1");
        Long savedId = categoryRepository.save(category);
        category.setDescription("test");
        Long updatedId = categoryRepository.update(category);

        assertEquals(savedId, updatedId);
   }
//    @Test
//    void findAllTest(){
//        Category category = new Category();
//        category.setName("test1");
//        categoryRepository.save(category);
//
//        assertEquals(1, categoryRepository.findAll().size());
//    }
}