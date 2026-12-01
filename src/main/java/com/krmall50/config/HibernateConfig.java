package com.krmall50.config;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.context.annotation.Bean;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

@Component
public class HibernateConfig {
    @Bean
    public static SessionFactory buildSessionFactory(){
        Configuration configuration = new Configuration().configure();
        Class<?>[] classes = {Game.class, Category.class, Inventory.class};
        for(Class<?> entity: classes){
            configuration.addAnnotatedClass(entity);
        }

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .applySetting("hibernate.connection.datasource", DatabaseConfig.getDataSource())
                .build();

        return configuration.buildSessionFactory(registry);
    }
}
