package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.*;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.OrderRepository;
import com.krmall50.service.*;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.sql.DataSource;
import java.math.BigDecimal;

public class Main
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationContextConfig.class);
        Game game = context.getBean(Game.class);
        Customer customer = context.getBean(Customer.class);
        Order order = context.getBean(Order.class);
        Inventory inventory = context.getBean(Inventory.class);
        OrderItem orderItem = context.getBean(OrderItem.class);

        GameService gameService = context.getBean(GameService.class);
        CustomerService customerService = context.getBean(CustomerService.class);
        CategoryService categoryService = context.getBean(CategoryService.class);
        OrderService orderService = context.getBean(OrderService.class);
        InventoryService inventoryService = context.getBean(InventoryService.class);
        OrderItemService orderItemService = context.getBean(OrderItemService.class);

        orderItem.setOrder(orderService.find(52L));
        orderItem.setGame(gameService.find(1552L));
        orderItem.setQuantity(2);
        orderItem.setPrice(orderItem.getGame().getPrice().multiply(new BigDecimal(orderItem.getQuantity())));

        orderItemService.save(orderItem);

    }
}
