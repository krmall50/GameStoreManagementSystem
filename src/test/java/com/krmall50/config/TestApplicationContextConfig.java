package com.krmall50.config;

import com.krmall50.model.*;
import com.krmall50.repository.*;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.SpringSessionContext;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = "com.krmall50",
        excludeFilters =
                {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = {ApplicationContextConfig.class, DatabaseConfig.class, HibernateConfig.class})})
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class TestApplicationContextConfig {
    private final static Dotenv dotenv = Dotenv.load();
    @Primary
    @Bean
    public PlatformTransactionManager testTransactionManager(@Qualifier("buildTestSessionFactory") SessionFactory sessionFactory){
        return new HibernateTransactionManager(sessionFactory);
    }
    @Bean
    public SessionFactory buildTestSessionFactory(@Qualifier("getTestDataSource") DataSource dataSource){
        org.hibernate.cfg.Configuration configuration = new org.hibernate.cfg.Configuration().configure();
        Class<?>[] classes = {Game.class, Category.class, Inventory.class, Customer.class, Order.class, OrderItem.class};
        for(Class<?> entity: classes){
            configuration.addAnnotatedClass(entity);
        }
        configuration.setProperty("hibernate.current_session_context_class", SpringSessionContext.class.getName());
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .applySetting("hibernate.connection.datasource", dataSource)
                .build();

        return configuration.buildSessionFactory(registry);
    }
    @Bean
    public static DataSource getTestDataSource(){
        final HikariConfig config = new HikariConfig();
        final HikariDataSource dataSource;
        config.setJdbcUrl(dotenv.get("DB_URL_TEST"));
        config.setUsername(dotenv.get("DB_USERNAME"));
        config.setPassword(dotenv.get("DB_PASSWORD"));

        config.setMaximumPoolSize(20);
        config.setMinimumIdle(2);
        dataSource = new HikariDataSource(config);
        return dataSource;
    }
}
