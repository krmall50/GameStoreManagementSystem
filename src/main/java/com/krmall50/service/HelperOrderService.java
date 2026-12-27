package com.krmall50.service;

import com.krmall50.model.Inventory;
import com.krmall50.model.OrderItem;
import com.krmall50.repository.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class HelperOrderService {
    private final OrderService orderService;
    private final OrderItemService orderItemService;
    private final OrderItemRepository orderItemRepository;
    private final InventoryService inventoryService;

    public HelperOrderService(OrderService orderService, OrderItemService orderItemService, OrderItemRepository orderItemRepository, InventoryService inventoryService) {
        this.orderService = orderService;
        this.orderItemService = orderItemService;
        this.orderItemRepository = orderItemRepository;
        this.inventoryService = inventoryService;
    }

    public Long removeOrderItem(OrderItem orderItem){
        if(!orderItemService.exists(orderItem)) return null;

        Inventory inventory = inventoryService.findByGame(orderItem.getGame());
        if(!inventoryService.exists(inventory)) return null;

        inventory.setQuantity(inventory.getQuantity() + orderItem.getQuantity());
        inventoryService.update(inventory);

        Long id = orderItemRepository.remove(orderItem);
        orderService.update(orderItem.getOrder());
        return id;
    }
}
