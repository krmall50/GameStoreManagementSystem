package com.krmall50.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class DatabaseConfig {
    private final static Dotenv dotenv = Dotenv.load();
    @Bean
    @Primary
    public static DataSource getDataSource(){
        final HikariConfig config = new HikariConfig();
        final HikariDataSource dataSource;
        config.setJdbcUrl(dotenv.get("DB_URL"));
        config.setUsername(dotenv.get("DB_USERNAME"));
        config.setPassword(dotenv.get("DB_PASSWORD"));

        config.setMaximumPoolSize(20);
        config.setMinimumIdle(2);
        dataSource = new HikariDataSource(config);
        return dataSource;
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
