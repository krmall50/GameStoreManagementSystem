package com.krmall50.config;

import com.krmall50.model.Game;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

@Component
public class HibernateConfig {
    @Bean
    public static SessionFactory buildSessionFactory(){
        org.hibernate.cfg.Configuration configuration = new Configuration().configure();
        Class<?>[] classes = {Game.class};
        for(Class<?> entity: classes){
            configuration.addAnnotatedClass(entity);
        }
        return configuration.buildSessionFactory();
    }
}
