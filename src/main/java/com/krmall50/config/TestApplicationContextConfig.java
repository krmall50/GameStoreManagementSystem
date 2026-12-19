package com.krmall50.config;

import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.CustomerRepository;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.InventoryRepository;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = "com.krmall50")
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class TestApplicationContextConfig {
    @Bean
    @Primary
    public GameRepository testGameRepository(@Qualifier("buildTestSessionFactory") SessionFactory sessionFactory){
        return new GameRepository(sessionFactory);
    }
    @Bean
    @Primary
    public CategoryRepository testCategoryRepository(@Qualifier("buildTestSessionFactory") SessionFactory sessionFactory){
        return new CategoryRepository(sessionFactory);
    }
    @Bean
    @Primary
    public CustomerRepository testCustomerRepository(@Qualifier("buildTestSessionFactory") SessionFactory sessionFactory){
        return new CustomerRepository(sessionFactory);
    }
    @Bean
    @Primary
    public InventoryRepository testInventoryRepository(@Qualifier("buildTestSessionFactory") SessionFactory sessionFactory){
        return new InventoryRepository(sessionFactory);
    }
}
