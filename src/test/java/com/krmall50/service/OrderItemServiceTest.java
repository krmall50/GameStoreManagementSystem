package com.krmall50.service;

import com.krmall50.model.*;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.OrderItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderItemServiceTest {
    @Mock
    private OrderItemRepository orderItemRepository;
    @Mock
    private GameService gameService;
    @Mock
    private InventoryService inventoryService;
    @InjectMocks
    private OrderItemService orderItemService;

    @Test
    void findTest(){
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);

        when(orderItemRepository.find(1L)).thenReturn(orderItem);
        OrderItem result = orderItemService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void saveTest(){
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setOrder(new Order());

        Game game = new Game();
        game.setPrice(BigDecimal.TEN);

        Inventory inventory = new Inventory();
        inventory.setQuantity(2);

        when(orderItemRepository.save(orderItem)).thenReturn(1L);
        when(gameService.exists(game)).thenReturn(true);
        when(inventoryService.findByGame(game)).thenReturn(inventory);
        Long savedId = orderItemService.save(orderItem, game, 1);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setOrder(new Order());

        when(orderItemRepository.remove(orderItem)).thenReturn(1L);
        when(orderItemRepository.find(1L)).thenReturn(orderItem);
        Long removedId = orderItemService.remove(orderItem);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setOrder(new Order());

        when(orderItemRepository.update(orderItem)).thenReturn(1L);
        when(orderItemRepository.find(1L)).thenReturn(orderItem);
        Long updatedId = orderItemService.update(orderItem);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(orderItemRepository.findAll()).thenReturn(new ArrayList<OrderItem>());
        List<OrderItem> orderItemList = orderItemService.findAll();

        assertEquals(new ArrayList<OrderItem>(), orderItemList);
    }
}