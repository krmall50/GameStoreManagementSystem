package com.krmall50.service;

import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import com.krmall50.model.Order;
import com.krmall50.model.OrderItem;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Transactional
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemService orderItemService;
    private final CustomerService customerService;

    public OrderService(OrderRepository orderRepository, OrderItemService orderItemService, CustomerService customerService) {
        this.orderRepository = orderRepository;
        this.orderItemService = orderItemService;
        this.customerService = customerService;
    }

    public Long save(Order order, Customer customer){
        if(order == null) return null;
        if(order.getTotalPrice() == null) order.setTotalPrice(BigDecimal.ZERO);
        if(!customerService.exists(customer)) return null;

        order.setCustomer(customer);
        return orderRepository.save(order);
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
    protected boolean exists(Order order){
        if(order == null) return false;
        Order order1 = orderRepository.find(order.getId());
        if (order1 == null) return false;
        return order1.getId() == order.getId();
    }
}
