package com.krmall50.service;

import com.krmall50.model.Order;
import com.krmall50.model.OrderItem;
import com.krmall50.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class HelperOrderService {
    private final OrderService orderService;
    private final OrderItemService orderItemService;
    private final OrderItemRepository orderItemRepository;

    public HelperOrderService(OrderService orderService, OrderItemService orderItemService, OrderItemRepository orderItemRepository) {
        this.orderService = orderService;
        this.orderItemService = orderItemService;
        this.orderItemRepository = orderItemRepository;
    }

    public Long remove(OrderItem orderItem){
        if(!orderItemService.exists(orderItem)) return null;
        Long id = orderItemRepository.remove(orderItem);
        orderService.update(orderItem.getOrder());

        return id;
    }
}
