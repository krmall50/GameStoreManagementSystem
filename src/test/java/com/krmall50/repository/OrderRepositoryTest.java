package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Customer;
import com.krmall50.model.Order;
import com.krmall50.model.Status;
import com.krmall50.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(TestApplicationContextConfig.class)
@Transactional
class OrderRepositoryTest {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerService customerService;
    private Order order;

    @BeforeEach
    void setUp(){
        order = createOrder();
    }

    @Test
    void saveTest() {
        Long id = orderRepository.save(order);
        assertNotNull(id);
        assertEquals(id, order.getId());
    }

    @Test
    void findTest(){
        Long savedId = orderRepository.save(order);
        Order found = orderRepository.find(savedId);

        assertNotNull(found);
        assertEquals(savedId, found.getId());
    }

    @Test
    void removeTest(){
        Long savedId = orderRepository.save(order);
        Long deletedId = orderRepository.remove(order);

        assertNotNull(deletedId);
        assertEquals(savedId, deletedId);
    }
    @Test
    void updateTest(){
        Long savedId = orderRepository.save(order);
        order.setTotalPrice(BigDecimal.TEN);
        Long updateId = orderRepository.update(order);

        assertNotNull(updateId);
        assertEquals(savedId, updateId);
    }
    @Test
    void findAllTest(){
        orderRepository.save(order);
        assertEquals(1, orderRepository.findAll().size());
    }

    Order createOrder(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);
        return order;
    }

}