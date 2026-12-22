package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.*;
import com.krmall50.service.CategoryService;
import com.krmall50.service.CustomerService;
import com.krmall50.service.GameService;
import com.krmall50.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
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
    private OrderItem orderItem;

    @BeforeEach
    void setUp(){
        orderItem = createOrderItem();
    }

    @Test
    void saveTest() {
        Long id = orderItemRepository.save(orderItem);
        assertNotNull(id);
        assertEquals(id, orderItem.getId());
    }
    @Test
    void findTest(){
        Long savedId = orderItemRepository.save(orderItem);
        OrderItem foundItem = orderItemRepository.find(savedId);
        assertEquals(savedId, foundItem.getId());
        assertNotNull(foundItem);
    }

    @Test
    void removeTest(){
        Long savedId = orderItemRepository.save(orderItem);
        Long removedId = orderItemRepository.remove(orderItem);
        assertEquals(savedId, removedId);
        assertNotNull(removedId);
    }
    @Test
    void updateTest(){
        Long savedId = orderItemRepository.save(orderItem);
        orderItem.setPrice(BigDecimal.ONE);
        Long updatedId = orderItemRepository.update(orderItem);
        assertEquals(savedId, updatedId);
        assertEquals(BigDecimal.ONE, orderItem.getPrice());
    }
    @Test
    void findAllTest(){
        orderItemRepository.save(orderItem);
        assertEquals(1, orderItemRepository.findAll().size());
    }

    OrderItem createOrderItem(){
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

        return orderItem;
    }

}