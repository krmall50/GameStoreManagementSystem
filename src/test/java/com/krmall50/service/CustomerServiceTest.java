package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.GameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    CustomerService customerService;

    private Customer customer;

    @BeforeEach
    void setUp(){
        customer = createCustomer();
    }

    protected Customer createCustomer(){
        Customer customer = new Customer();
        customer.setName("test");
        customer.setEmail("test");
        return customer;
    }

    @Test
    void findTest(){
        customer.setId(1L);

        when(customerRepository.find(1L)).thenReturn(customer);
        Customer foundCustomer = customerService.find(1L);

        assertNotNull(foundCustomer);
        assertEquals(customer, foundCustomer);
    }
    @Test
    void saveTest(){
        when(customerRepository.save(customer)).thenReturn(1L);
        Long savedId = customerService.save(customer);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        customer.setId(1L);

        when(customerRepository.remove(customer)).thenReturn(1L);
        when(customerRepository.find(1L)).thenReturn(customer);
        Long removedId = customerService.remove(customer);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        customer.setId(1L);

        when(customerRepository.update(customer)).thenReturn(1L);
        when(customerRepository.find(1L)).thenReturn(customer);
        Long updatedId = customerService.update(customer);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(customerRepository.findAll()).thenReturn(new ArrayList<Customer>());
        List<Customer> customers = customerService.findAll();

        assertEquals(new ArrayList<Customer>(), customers);
    }
}