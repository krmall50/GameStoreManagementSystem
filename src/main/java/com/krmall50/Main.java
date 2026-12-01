package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.config.DatabaseConfig;
import com.krmall50.config.HibernateConfig;
import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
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
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        Transaction tx = sessionFactory.getCurrentSession().beginTransaction();
        Game game = context.getBean(Game.class);
        Category category = new Category();
        category.setName("cat1");
        category.setId(1);
        game.setTitle("Game10");
        game.setPrice(new BigDecimal(3));
        game.setCategoryId(category);
        game.setId(202);
        Inventory inventory = context.getBean(Inventory.class);
        inventory.setGame(game);
        inventory.setQuantity(600);

        sessionFactory.getCurrentSession().persist(inventory);
        tx.commit();
    }
}
