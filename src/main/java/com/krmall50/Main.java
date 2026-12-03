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
        Game game = context.getBean(Game.class);
        GameRepository gameRepository = context.getBean(GameRepository.class);

        long id = gameRepository.remove(gameRepository.find(1152));
        System.out.println(id);
    }
}
