package com.krmall50.service;

import com.krmall50.model.*;
import com.krmall50.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemService orderItemService;
    private final CustomerService customerService;
    private final InventoryService inventoryService;

    public OrderService(OrderRepository orderRepository, OrderItemService orderItemService, CustomerService customerService, InventoryService inventoryService) {
        this.orderRepository = orderRepository;
        this.orderItemService = orderItemService;
        this.customerService = customerService;
        this.inventoryService = inventoryService;
    }

    public Long save(Order order, Customer customer){
        if(order == null) return null;
        if(order.getTotalPrice() == null) order.setTotalPrice(BigDecimal.ZERO);
        if(!customerService.exists(customer)) return null;

        order.setStatus(Status.PENDING);
        order.setCustomer(customer);
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }
    public Long confirmOrder(Order order){
        if(order == null) return null;
        if(!exists(order)) return null;
        if(order.getStatus() != Status.PENDING) return null;
        order.setStatus(Status.CONFIRMED);
        return orderRepository.update(order);
    }
    public Long processOrder(Order order){
        if(order == null) return null;
        if(!exists(order)) return null;
        if(order.getStatus() != Status.CONFIRMED) return null;
        order.setStatus(Status.PROCESSING);
        return orderRepository.update(order);
    }
    public Long shipOrder(Order order){
        if(order == null) return null;
        if(!exists(order)) return null;
        if(order.getStatus() != Status.PROCESSING) return null;
        order.setStatus(Status.SHIPPED);
        return orderRepository.update(order);
    }
    public Long deliverOrder(Order order){
        if(order == null) return null;
        if(!exists(order)) return null;
        if(order.getStatus() != Status.SHIPPED) return null;
        order.setStatus(Status.DELIVERED);
        return orderRepository.update(order);
    }
    public Long cancelOrder(Order order){
        if(order == null) return null;
        if(!exists(order)) return null;
        if(order.getStatus() == Status.CANCELLED || order.getStatus() == Status.DELIVERED) return null;

        List<OrderItem> items = orderItemService.findByOrder(order);
        for(OrderItem item: items){
            Inventory inventory = inventoryService.findByGame(item.getGame());
            if (!inventoryService.exists(inventory)) return null;
            inventory.setQuantity(inventory.getQuantity() + item.getQuantity());
            inventoryService.update(inventory);
        }

        order.setStatus(Status.CANCELLED);
        return orderRepository.update(order);
    }
    public Order find(Long id){
        return orderRepository.find(id);
    }
    public Long remove(Order order){
        if(!exists(order)) return null;
        return orderRepository.remove(order);
    }
    public Long update(Order order){
        if(!exists(order)) return null;

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> orderItems = orderItemService.findByOrder(order);

        for(OrderItem orderItem: orderItems) total = total.add(orderItem.getPrice());
        order.setTotalPrice(total);

        return orderRepository.update(order);
    }
    public Long deleteOrder(Order order){
        return orderRepository.remove(order);
    }
    public List<Order> findAll(){
        return orderRepository.findAll();
    }
    protected boolean exists(Order order){
        if(order == null) return false;
        Order order1 = orderRepository.find(order.getId());
        if (order1 == null) return false;
        return order1.getId() == order.getId();
    }
}
