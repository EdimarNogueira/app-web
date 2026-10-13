package com.exemplo.app;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfig {

    @Bean
    @ServiceConnection   // o Spring descobre url/usuário/senha do container sozinho
    PostgreSQLContainer postgres() {
        return new PostgreSQLContainer("postgres:18");
    }
}
