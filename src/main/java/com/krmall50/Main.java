package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.*;
import com.krmall50.repository.GameRepository;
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
//        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
//        Transaction tx = sessionFactory.getCurrentSession().beginTransaction();
        Game game = context.getBean(Game.class);

        GameRepository gameRepository = context.getBean(GameRepository.class);
//        Game game1 = gameRepository.find(1152);
//        System.out.println(game1.getTitle());
        Category category = new Category();
        category.setName("cat1");
        category.setId(1);

        game.setTitle("Game5");
        game.setPrice(new BigDecimal(3));
        game.setCategoryId(category);
        game.setReleaseYear(2025);
//
        long id = gameRepository.save(game);
        System.out.println(id);
//        gameRepository.save(game);
//        Inventory inventory = context.getBean(Inventory.class);
//        inventory.setGame(game);
//        inventory.setQuantity(600);
//
//        Customer customer = context.getBean(Customer.class);
//        customer.setId(5);
//        customer.setName("john");
//        customer.setEmail("tder@mail.ru");
//
//        Order order = context.getBean(Order.class);
//        order.setStatus(Status.STATUS1);
//        order.setCustomer(customer);
//        order.setTotalPrice(new BigDecimal(70));
//        order.setId(1);
//
//        OrderItem orderItem = context.getBean(OrderItem.class);
//        orderItem.setGame(game);
//        orderItem.setPrice(new BigDecimal(6));
//        orderItem.setQuantity(6);
//        orderItem.setOrder(order);


//        sessionFactory.getCurrentSession().persist(game);
//        tx.commit();
    }
}
