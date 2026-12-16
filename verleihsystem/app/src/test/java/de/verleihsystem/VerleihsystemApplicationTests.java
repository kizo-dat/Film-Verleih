package de.verleihsystem;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
class VerleihsystemApplicationTests {

    @Test
    void contextLoads() {
    }
}
