package com.krmall50.repository;

import com.krmall50.config.TestApplicationContextConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Customer;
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

    @Test
    void saveTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        Long id = customerRepository.save(customer);

        assertNotNull(id);
    }
    @Test
    void findTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");

        Long id = customerRepository.save(customer);
        Customer customerFound = customerRepository.find(id);

        assertEquals(id, customerFound.getId());
    }
    @Test
    void removeTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");

        Long id = customerRepository.save(customer);
        Long deletedId = customerRepository.remove(customer);

        assertEquals(id, deletedId);
    }
    @Test
    void updateTest(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");

        Long id = customerRepository.save(customer);
        customer.setName("test1");
        Long updatedId = customerRepository.update(customer);

        assertEquals(id, updatedId);
    }
//    @Test
//    void findAllTest(){
//        Category category = new Category();
//        category.setName("test1");
//        categoryRepository.save(category);
//
//        assertEquals(1, categoryRepository.findAll().size());
//    }
}
