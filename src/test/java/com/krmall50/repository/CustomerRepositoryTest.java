package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(TestApplicationContextConfig.class)
@Transactional
class CustomerRepositoryTest {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ApplicationContext context;
    private Customer customer;


    @BeforeEach
    void setUp(){
        customer = createCustomer();
    }

    @Test
    void saveTest(){
        Long id = customerRepository.save(customer);

        assertNotNull(id);
        assertEquals(id, customer.getId());
    }
    @Test
    void findTest(){
        Long id = customerRepository.save(customer);
        Customer customerFound = customerRepository.find(id);

        assertEquals(id, customerFound.getId());
        assertNotNull(id);
        assertNotNull(customerFound);
    }
    @Test
    void removeTest(){
        Long id = customerRepository.save(customer);
        Long deletedId = customerRepository.remove(customer);

        assertEquals(id, deletedId);
    }
    @Test
    void updateTest(){
        Long id = customerRepository.save(customer);
        customer.setName("test1");
        Long updatedId = customerRepository.update(customer);

        assertEquals(id, updatedId);
    }

    Customer createCustomer(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        return customer;
    }
    @Test
    void findAllTest(){
        customerRepository.save(customer);
        assertEquals(1, customerRepository.findAll().size());
    }
}
