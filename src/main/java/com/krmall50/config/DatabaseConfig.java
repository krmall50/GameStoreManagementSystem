package com.krmall50.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import javax.sql.DataSource;

public class DatabaseConfig {
    private final static Dotenv dotenv = Dotenv.load();
    @Bean
    public static DataSource getDataSource(){
        HikariConfig config = new HikariConfig();

        config.setPassword(dotenv.get("DB_PASSWORD"));
        config.setUsername(dotenv.get("DB_USERNAME"));
        config.setJdbcUrl(dotenv.get("DB_URL"));

        config.setMaximumPoolSize(20);
        config.setMinimumIdle(2);

        return config.getDataSource();
    }
}
