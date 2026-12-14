package com.krmall50.config;

import com.krmall50.model.*;
import com.krmall50.repository.GameRepository;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.hibernate.cfg.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.SpringSessionContext;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.*;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Component
public class HibernateConfig {
    @Bean
    @Primary
    public static SessionFactory buildSessionFactory(){
        Configuration configuration = new Configuration().configure();
        Class<?>[] classes = {Game.class, Category.class, Inventory.class, Customer.class, Order.class, OrderItem.class};
        for(Class<?> entity: classes){
            configuration.addAnnotatedClass(entity);
        }
        configuration.setProperty("hibernate.current_session_context_class", SpringSessionContext.class);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .applySetting("hibernate.connection.datasource", DatabaseConfig.getDataSource())
                .build();

        return configuration.buildSessionFactory(registry);
    }
    @Bean
    @Qualifier
    public static SessionFactory buildTestSessionFactory(){
        Configuration configuration = new Configuration().configure();
        Class<?>[] classes = {Game.class, Category.class, Inventory.class, Customer.class, Order.class, OrderItem.class};
        for(Class<?> entity: classes){
            configuration.addAnnotatedClass(entity);
        }
        configuration.setProperty("hibernate.current_session_context_class", SpringSessionContext.class);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .applySetting("hibernate.connection.datasource", DatabaseConfig.getTestDataSource())
                .build();

        return configuration.buildSessionFactory(registry);
    }
    @Bean
    public PlatformTransactionManager transactionManager(SessionFactory sessionFactory){
        return new HibernateTransactionManager(sessionFactory);
    }
}
