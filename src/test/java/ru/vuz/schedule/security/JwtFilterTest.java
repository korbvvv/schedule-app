package ru.vuz.schedule.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class JwtFilterTest {

    @Autowired
    private JwtFilter jwtFilter;

    @Test
    public void testJwtFilterNotNull() {
        assertThat(jwtFilter).isNotNull();
    }
}