package com.krmall50.repository;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//@ExtendWith(MockitoExtension.class)
@SpringJUnitConfig(TestApplicationContextConfig.class)
@Transactional
class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ApplicationContext context;

    @Test
    void saveTest(){
        Category category = context.getBean(Category.class);
        category.setName("test");
        Long catId = categoryRepository.save(category);
        category.setId(catId);

        Game game = context.getBean(Game.class);
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);

        Long gameId = gameRepository.save(game);
        assertNotNull(gameId);
    }
    @Test
    void findTest(){
        Category category = new Category();
        category.setName("test1");
        Long catId = categoryRepository.save(category);
        category.setId(catId);

        Game game = new Game();
        game.setTitle("test1");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);

        Long gameId = gameRepository.save(game);
        Game foundGame = gameRepository.find(gameId);

        assertEquals(gameId, foundGame.getId());
    }
    @Test
    void removeTest(){
        Category category = new Category();
        category.setName("test1");
        Long catId = categoryRepository.save(category);
        category.setId(catId);

        Game game = new Game();
        game.setTitle("test1");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        Long savedId = gameRepository.save(game);
        Long deletedId = gameRepository.remove(game);

        assertEquals(savedId, deletedId);
    }
    @Test
    void updateTest(){
        Category category = new Category();
        category.setName("test1");
        Long catId = categoryRepository.save(category);
        category.setId(catId);

        Game game = new Game();
        game.setTitle("test1");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        Long savedId = gameRepository.save(game);

        game.setTitle("test2");
        Long updatedId = gameRepository.update(game);

        assertEquals(savedId, updatedId);
    }
//    @Test
//    void findAllTest(){
//        Category category = new Category();
//        category.setName("test1");
//        categoryRepository.save(category);
//
//        Game game = new Game();
//        game.setTitle("test1");
//        game.setPrice(BigDecimal.TEN);
//        game.setCategory(category);
//        gameRepository.save(game);
//
//        assertEquals(1, gameRepository.findAll().size());
//    }
}