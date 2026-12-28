package com.krmall50.service;

import com.krmall50.model.*;
import com.krmall50.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final GameService gameService;
    private final InventoryService inventoryService;

    public OrderItemService(OrderItemRepository orderItemRepository, GameService gameService, InventoryService inventoryService) {
        this.orderItemRepository = orderItemRepository;
        this.gameService = gameService;
        this.inventoryService = inventoryService;
    }

    public Long save(OrderItem orderItem, Game game, int quantity){
        if (orderItem == null) return null;
        if (orderItem.getOrder() == null) return null;
        if (quantity <= 0) return null;

        if(!gameService.exists(game)) return null;

        Inventory inventory = inventoryService.findByGame(game);
        if (inventory == null) return null;
        if(!inventoryService.exists(inventory)) return null;
        if(inventory.getQuantity() <= 0) return null;

        int inventoryQuantity = inventory.getQuantity()-quantity;

        if (inventoryQuantity < 0) return null;
        orderItem.setGame(game);
        orderItem.setQuantity(quantity);

        inventory.setQuantity(inventoryQuantity);
        orderItem.setPrice(new BigDecimal(quantity).multiply(game.getPrice()));

        inventoryService.update(inventory);
        return orderItemRepository.save(orderItem);
    }
    public OrderItem find(Long id){
        return orderItemRepository.find(id);
    }
    public List<OrderItem> findByOrder(Order order){
        return orderItemRepository.findByOrder(order);
    }

    public Long update(OrderItem orderItem){
        if(!exists(orderItem)) return null;
        if (orderItem.getQuantity() < 0) return null;

        OrderItem oldOrderItem = orderItemRepository.find(orderItem.getId());
        Game oldGame = oldOrderItem.getGame();
        boolean gameChanged = !Objects.equals(oldGame.getId(), orderItem.getGame().getId());

        if (gameChanged) {
            Inventory oldInventory = inventoryService.findByGame(oldGame);
            if (!inventoryService.exists(oldInventory)) return null;
            oldInventory.setQuantity(oldInventory.getQuantity() + oldOrderItem.getQuantity());
            inventoryService.update(oldInventory);
        }

        Inventory inventory = inventoryService.findByGame(orderItem.getGame());
        if (inventory == null) return null;

        int quantity;
        if (gameChanged) quantity = inventory.getQuantity() - orderItem.getQuantity();
        else quantity = (inventory.getQuantity() + oldOrderItem.getQuantity()) - orderItem.getQuantity();

        if(quantity < 0) return null;

        inventory.setQuantity(quantity);
        inventoryService.update(inventory);

        return orderItemRepository.update(orderItem);
    }
    public List<OrderItem> findAll(){
        return orderItemRepository.findAll();
    }
    protected boolean exists(OrderItem orderItem){
        if(orderItem == null) return false;
        OrderItem orderItem1 = orderItemRepository.find(orderItem.getId());
        if (orderItem1 == null) return false;
        return orderItem1.getId() == orderItem.getId();
    }
}
