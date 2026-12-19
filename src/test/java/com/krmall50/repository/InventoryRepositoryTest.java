package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import com.krmall50.service.CategoryService;
import com.krmall50.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@Transactional
@SpringJUnitConfig(TestApplicationContextConfig.class)
class InventoryRepositoryTest {
    @Autowired
    private InventoryRepository inventoryRepository;
    @Autowired
    private GameService gameService;
    @Autowired
    private CategoryService categoryService;

    @Test
    void saveTest(){
        Category category = new Category();
        category.setName("test");
        categoryService.save(category);

        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        gameService.save(game);

        Inventory inventory = new Inventory();
        inventory.setGame(game);
        inventory.setQuantity(1);

        Long id = inventoryRepository.save(inventory);

        assertNotNull(id);
    }
    @Test
    void findTest(){
        Category category = new Category();
        category.setName("test");
        categoryService.save(category);

        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        gameService.save(game);

        Inventory inventory = new Inventory();
        inventory.setGame(game);
        inventory.setQuantity(1);

        Long inventoryId = inventoryRepository.save(inventory);

        Inventory foundInventory = inventoryRepository.find(inventoryId);

        assertEquals(inventoryId, foundInventory.getId());
    }
    @Test
    void removeTest(){
        Category category = new Category();
        category.setName("test");
        categoryService.save(category);

        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        gameService.save(game);

        Inventory inventory = new Inventory();
        inventory.setGame(game);
        inventory.setQuantity(1);

        Long inventoryId = inventoryRepository.save(inventory);
        Long deletedId = inventoryRepository.remove(inventory);

        assertEquals(inventoryId, deletedId);
    }
    @Test
    void updateTest(){
        Category category = new Category();
        category.setName("test");
        categoryService.save(category);

        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);
        gameService.save(game);

        Inventory inventory = new Inventory();
        inventory.setGame(game);
        inventory.setQuantity(1);

        Long inventoryId = inventoryRepository.save(inventory);
        inventory.setQuantity(2);
        Long updatedId = inventoryRepository.update(inventory);

        assertEquals(inventoryId, updatedId);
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