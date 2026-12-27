package com.krmall50.service;

import com.krmall50.model.*;
import com.krmall50.repository.OrderItemRepository;
import org.junit.jupiter.api.BeforeEach;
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
    @Mock
    private OrderService orderService;
    @Mock
    private OrderItemService orderItemServiceMock;
    @InjectMocks
    private OrderItemService orderItemService;
    @InjectMocks
    private HelperOrderService helperOrderService;

    private OrderItem orderItem;

    @BeforeEach
    void setUp(){
        orderItem = createOrderitem();
    }

    OrderItem createOrderitem(){
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(new Order());
        return orderItem;
    }

    @Test
    void findTest(){
        orderItem.setId(1L);

        when(orderItemRepository.find(1L)).thenReturn(orderItem);
        OrderItem result = orderItemService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void saveTest(){
        orderItem.setId(1L);

        Game game = new Game();
        game.setPrice(BigDecimal.TEN);

        Inventory inventory = new Inventory();
        inventory.setQuantity(2);

        when(orderItemRepository.save(orderItem)).thenReturn(1L);
        when(gameService.exists(game)).thenReturn(true);
        when(inventoryService.exists(inventory)).thenReturn(true);
        when(inventoryService.findByGame(game)).thenReturn(inventory);
        Long savedId = orderItemService.save(orderItem, game, 1);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        orderItem.setId(1L);
        Inventory inventory  = new Inventory();
        inventory.setQuantity(1);
        orderItem.setQuantity(1);

        when(orderItemRepository.remove(orderItem)).thenReturn(1L);
        when(orderItemServiceMock.exists(orderItem)).thenReturn(true);
        when(inventoryService.findByGame(orderItem.getGame())).thenReturn(inventory);
        when(inventoryService.exists(inventory)).thenReturn(true);
        Long removedId = helperOrderService.removeOrderItem(orderItem);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        orderItem.setId(1L);
        orderItem.setQuantity(2);
        Game game = new Game();
        game.setId(1L);
        orderItem.setGame(game);

        Inventory inventory = new Inventory();
        inventory.setQuantity(5);

        when(orderItemRepository.update(orderItem)).thenReturn(1L);
        when(orderItemRepository.find(1L)).thenReturn(orderItem);
        when(inventoryService.findByGame(orderItem.getGame())).thenReturn(inventory);
        when(orderItemRepository.find(orderItem.getId())).thenReturn(orderItem);
        Long updatedId = orderItemService.update(orderItem);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(orderItemRepository.findAll()).thenReturn(new ArrayList<OrderItem>());
        List<OrderItem> orderItemList = orderItemService.findAll();

        assertEquals(new ArrayList<OrderItem>(), orderItemList);
    }
    @Test
    void negativeQuantityTest(){
        Long id = orderItemService.save(orderItem, new Game(), -1);

        assertNull(id);
    }

    @Test
    void nonExistingInventoryTest(){
        Game game = new Game();
        when(inventoryService.findByGame(game)).thenReturn(null);
        when(gameService.exists(game)).thenReturn(true);

        Long id = orderItemService.save(orderItem, game, 2);

        assertNull(id);
    }
    @Test
    void outOfStockTest(){
        Inventory inventory = new Inventory();
        inventory.setQuantity(1);

        Game game = new Game();

        when(gameService.exists(game)).thenReturn(true);
        when(inventoryService.findByGame(game)).thenReturn(inventory);
        when(inventoryService.exists(inventory)).thenReturn(true);

        Long id = orderItemService.save(orderItem, game, 2);

        assertNull(id);
    }
}