package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.*;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.OrderRepository;
import com.krmall50.service.CategoryService;
import com.krmall50.service.CustomerService;
import com.krmall50.service.GameService;
import com.krmall50.service.OrderService;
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

        CustomerService customerService = context.getBean(CustomerService.class);
        CategoryService categoryService = context.getBean(CategoryService.class);
        OrderService orderService = context.getBean(OrderService.class);

        order.setCustomer(customerService.find(152));
        order.setTotalPrice(new BigDecimal(9900));

        orderService.save(order);



    }
}
