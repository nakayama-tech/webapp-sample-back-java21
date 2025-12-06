package com.ntech.config;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server h2ConsoleServer() throws SQLException {
        return Server.createWebServer("-webPort", "8082", "-webAllowOthers");
    }
}
