package com.krmall50.service;

import com.krmall50.model.Inventory;
import com.krmall50.model.Order;
import com.krmall50.model.OrderItem;
import com.krmall50.repository.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public Long save(OrderItem orderItem){
        if (orderItem == null) return null;
        if (orderItem.getGame() == null) return null;
        if (orderItem.getQuantity() == null) return null;
        if (orderItem.getOrder() == null) return null;
        return orderItemRepository.save(orderItem);
    }
    public OrderItem find(Long id){
        return orderItemRepository.find(id);
    }
    public Long remove(OrderItem orderItem){
        if(!exists(orderItem)) return null;
        return orderItemRepository.remove(orderItem);
    }
    public Long update(OrderItem orderItem){
        if(!exists(orderItem)) return null;
        return orderItemRepository.update(orderItem);
    }
    private boolean exists(OrderItem orderItem){
        if(orderItem == null) return false;
        OrderItem orderItem1 = orderItemRepository.find(orderItem.getId());
        if (orderItem1 == null) return false;
        return orderItem1.getId() == orderItem.getId();
    }
}
