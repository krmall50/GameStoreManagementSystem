package com.krmall50.service;

import com.krmall50.model.*;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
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
    @Mock
    InventoryService inventoryService;
    @InjectMocks
    OrderService orderService;

    private Order order;

    @BeforeEach
    void setUp(){
        order = createOrder();
    }

    Order createOrder(){
        return new Order();
    }

    @Test
    void findTest(){
        order.setId(1L);

        when(orderRepository.find(1L)).thenReturn(order);

        Order result = orderService.find(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
    @Test
    void saveTest(){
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
        order.setId(1L);

        when(orderRepository.remove(order)).thenReturn(1L);
        when(orderRepository.find(1L)).thenReturn(order);
        Long removedId = orderService.remove(order);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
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
        order.setId(1L);
        order.setStatus(Status.PENDING);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.confirmOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void shipOrderTest(){
        order.setId(1L);
        order.setStatus(Status.PROCESSING);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.shipOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void deliverOrderTest(){
        order.setId(1L);
        order.setStatus(Status.SHIPPED);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.deliverOrder(order);

        assertEquals(1L, id);
    }
    @Test
    void cancelOrderTest(){
        order.setId(1L);
        order.setStatus(Status.CONFIRMED);

        when(orderRepository.find(1L)).thenReturn(order);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.cancelOrder(order);

        assertEquals(1L, id);
    }

    @Test
    void cancelOrderRestockInventoryTest(){
        order.setStatus(Status.CONFIRMED);
        order.setId(1L);

        List<OrderItem> items = new ArrayList<>();

        Game game = new Game();

        OrderItem item = new OrderItem();
        item.setQuantity(1);
        item.setGame(game);
        items.add(item);

        Inventory inventory = new Inventory();
        inventory.setId(1L);
        inventory.setQuantity(1);

        when(orderRepository.find(order.getId())).thenReturn(order);
        when(orderItemServiceMock.findByOrder(order)).thenReturn(items);
        when(inventoryService.findByGame(game)).thenReturn(inventory);
        when(inventoryService.update(inventory)).thenReturn(1L);
        when(inventoryService.exists(inventory)).thenReturn(true);
        when(orderRepository.update(order)).thenReturn(1L);

        Long id = orderService.cancelOrder(order);

        assertEquals(2, inventory.getQuantity());
        assertNotNull(id);
        assertEquals(Status.CANCELLED, order.getStatus());
    }

    @Test
    void cancelDeliveredOrderTest(){
        order.setStatus(Status.DELIVERED);
        order.setId(1L);

        when(orderRepository.find(order.getId())).thenReturn(order);
        Long id = orderService.cancelOrder(order);

        assertNull(id);
    }

    @Test
    void confirmConfirmedOrderTest(){
        order.setStatus(Status.CONFIRMED);
        order.setId(1L);

        Long id = orderService.confirmOrder(order);

        assertNull(id);
    }
}