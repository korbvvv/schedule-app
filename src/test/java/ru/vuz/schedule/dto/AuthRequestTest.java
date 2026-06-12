package ru.vuz.schedule.dto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class AuthRequestTest {

    @Test
    public void testAuthRequestSettersAndGetters() {
        AuthRequest request = new AuthRequest();
        request.setUsername("admin");
        request.setPassword("admin123");

        assertThat(request.getUsername()).isEqualTo("admin");
        assertThat(request.getPassword()).isEqualTo("admin123");
    }

    @Test
    public void testAuthRequestEmpty() {
        AuthRequest request = new AuthRequest();

        assertThat(request.getUsername()).isNull();
        assertThat(request.getPassword()).isNull();
    }
}