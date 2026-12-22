package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import com.krmall50.service.CategoryService;
import com.krmall50.service.GameService;
import org.junit.jupiter.api.BeforeEach;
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
    private Inventory inventory;

    @BeforeEach
    void setUp(){
        inventory = createInventory();
    }
    @Test
    void saveTest(){
        Long id = inventoryRepository.save(inventory);

        assertNotNull(id);
    }
    @Test
    void findTest(){
        Long inventoryId = inventoryRepository.save(inventory);
        Inventory foundInventory = inventoryRepository.find(inventoryId);

        assertEquals(inventoryId, foundInventory.getId());
        assertNotNull(foundInventory);
    }
    @Test
    void removeTest(){
        Long inventoryId = inventoryRepository.save(inventory);
        Long deletedId = inventoryRepository.remove(inventory);

        assertEquals(inventoryId, deletedId);
        assertNotNull(deletedId);
    }
    @Test
    void updateTest(){
        Long inventoryId = inventoryRepository.save(inventory);
        inventory.setQuantity(2);
        Long updatedId = inventoryRepository.update(inventory);

        assertEquals(inventoryId, updatedId);
        assertEquals(2, inventory.getQuantity());
    }

    Inventory createInventory(){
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
        return inventory;
    }
    @Test
    void findAllTest(){
        inventoryRepository.save(inventory);
        assertEquals(1, inventoryRepository.findAll().size());
    }
}