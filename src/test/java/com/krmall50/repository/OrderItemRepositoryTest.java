package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.*;
import com.krmall50.service.CategoryService;
import com.krmall50.service.CustomerService;
import com.krmall50.service.GameService;
import com.krmall50.service.OrderService;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(TestApplicationContextConfig.class)
@Transactional
class OrderItemRepositoryTest {
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private GameService gameService;
    @Autowired
    private CategoryService categoryService;

    @Test
    void saveTest() {
        Category category = new Category();
        category.setName("test");
        Long catId = categoryService.save(category);
        category.setId(catId);

        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.TEN);
        game.setCategory(category);

        gameService.save(game);

        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);

        orderService.save(order, customer);

        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setGame(game);
        orderItem.setPrice(BigDecimal.TEN);
        orderItem.setQuantity(2);

        Long id = orderItemRepository.save(orderItem);

        assertNotNull(id);
    }

}