package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.InventoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {
    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private InventoryService inventoryService;

    private Inventory inventory;

    @BeforeEach
    void setUp(){
        inventory = createInventory();
    }

    Inventory createInventory(){
        Inventory inventory = new Inventory();
        inventory.setGame(new Game());
        inventory.setQuantity(1);
        return inventory;
    }

    @Test
    void findTest(){
        inventory.setId(1L);

        when(inventoryRepository.find(1L)).thenReturn(inventory);

        Inventory result = inventoryService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
    @Test
    void saveTest(){
        when(inventoryRepository.save(inventory)).thenReturn(1L);
        Long savedId = inventoryService.save(inventory);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        inventory.setId(1L);

        when(inventoryRepository.remove(inventory)).thenReturn(1L);
        when(inventoryRepository.find(1L)).thenReturn(inventory);
        Long removedId = inventoryService.remove(inventory);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        inventory.setId(1L);

        when(inventoryRepository.update(inventory)).thenReturn(1L);
        when(inventoryRepository.find(1L)).thenReturn(inventory);
        Long updatedId = inventoryService.update(inventory);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(inventoryRepository.findAll()).thenReturn(new ArrayList<Inventory>());
        List<Inventory> inventories = inventoryService.findAll();

        assertEquals(new ArrayList<Inventory>(), inventories);
    }
}