package com.br.rpatetti.ex_spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(classes = ExSpringApplication.class)
class ExSpringApplicationTests {
    @Test
    void contextLoads() {
    }
}
