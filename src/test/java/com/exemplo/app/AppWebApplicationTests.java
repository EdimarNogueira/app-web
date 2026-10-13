package com.exemplo.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfig.class)
class AppWebApplicationTests {

    @Test
    void contextLoads() {
        // sobe a aplicação inteira (com Flyway rodando a V1 no container) e verifica que nada quebra
    }
}
