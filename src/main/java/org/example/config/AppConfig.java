package org.example.config;

import org.example.database.DatabaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")
public class AppConfig {

    DatabaseConnection db;

    @Bean(initMethod = "init", destroyMethod = "cleanUp")
    public DatabaseConnection dbConnection(){
        return new DatabaseConnection();
    }
}
