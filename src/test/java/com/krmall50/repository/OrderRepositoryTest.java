package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Customer;
import com.krmall50.model.Order;
import com.krmall50.model.Status;
import com.krmall50.service.CustomerService;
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

    @Test
    void saveTest() {
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);

        Long id = orderRepository.save(order);
        assertNotNull(id);
    }

    @Test
    void findTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);

        Long savedId = orderRepository.save(order);
        Order found = orderRepository.find(savedId);

        assertEquals(savedId, found.getId());
    }

    @Test
    void removeTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);

        Long savedId = orderRepository.save(order);
        Long deletedId = orderRepository.remove(order);

        assertEquals(savedId, deletedId);
    }
    @Test
    void updateTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        customerService.save(customer);

        Order order = new Order();
        order.setTotalPrice(BigDecimal.ONE);
        order.setCustomer(customer);

        Long savedId = orderRepository.save(order);
        order.setTotalPrice(BigDecimal.TEN);
        Long updateId = orderRepository.update(order);

        assertEquals(savedId, updateId);
    }
}