package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.*;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.OrderRepository;
import com.krmall50.service.GameService;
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
        GameRepository gameRepository = context.getBean(GameRepository.class);
        CustomerRepository customerRepository = context.getBean(CustomerRepository.class);
        CategoryRepository categoryRepository = context.getBean(CategoryRepository.class);
        OrderRepository orderRepository = context.getBean(OrderRepository.class);

        GameService service = context.getBean(GameService.class);

//        orderRepository.findAll().forEach(s -> System.out.println(s.getId()));
        Game game2 = context.getBean(Game.class);
        game2.setId(1234L);
        //Game game1 = service.find(1202L);
        System.out.println(service.exists(game2));
//        game1.setPrice(new BigDecimal(700));
//        gameRepository.findAll().forEach(s -> System.out.println(s.getTitle()));
    }
}
