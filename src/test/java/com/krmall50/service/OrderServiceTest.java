package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Order;
import com.krmall50.model.Status;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    OrderRepository orderRepository;
    @Mock
    CustomerRepository customerRepository;
    @Mock
    CustomerService customerServiceMock;
    @Mock
    OrderItemService orderItemServiceMock;
    @InjectMocks
    OrderService orderService;

    @Test
    void findTest(){
        Order order = new Order();
        order.setId(1L);

        when(orderRepository.find(1L)).thenReturn(order);

        Order result = orderService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
    @Test
    void saveTest(){
        Order order = new Order();

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("test");
        customer.setEmail("test");

        when(customerServiceMock.exists(customer)).thenReturn(true);
        when(orderRepository.save(order)).thenReturn(1L);
        Long savedId = orderService.save(order, customer);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        Order order = new Order();
        order.setId(1L);

        when(orderRepository.remove(order)).thenReturn(1L);
        when(orderRepository.find(1L)).thenReturn(order);
        Long removedId = orderService.remove(order);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        Order order = new Order();
        order.setId(1L);

        when(orderRepository.update(order)).thenReturn(1L);
        when(orderRepository.find(1L)).thenReturn(order);
        Long updatedId = orderService.update(order);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(orderRepository.findAll()).thenReturn(new ArrayList<Order>());
        List<Order> categories = orderService.findAll();

        assertEquals(new ArrayList<Order>(), categories);
    }
    @Test
    void confirmOrderTest(){
        Order order = new Order();
        order.setId(1L);
        order.setStatus(Status.PENDING);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.confirmOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void shipOrderTest(){
        Order order = new Order();
        order.setId(1L);
        order.setStatus(Status.CONFIRMED);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.shipOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void deliverOrderTest(){
        Order order = new Order();
        order.setId(1L);
        order.setStatus(Status.SHIPPED);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.deliverOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void cancelOrderTest(){
        Order order = new Order();
        order.setId(1L);
        order.setStatus(Status.CONFIRMED);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.cancelOrder(order);

        assertEquals(1L, id);
    }
}