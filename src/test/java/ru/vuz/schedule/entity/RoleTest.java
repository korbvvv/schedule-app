package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class RoleTest {

    @Test
    public void testRoleBuilder() {
        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE_USER");

        assertThat(role.getId()).isEqualTo(1L);
        assertThat(role.getName()).isEqualTo("ROLE_USER");
    }

    @Test
    public void testRoleConstructor() {
        Role role = new Role("ROLE_ADMIN");

        assertThat(role.getName()).isEqualTo("ROLE_ADMIN");
    }
}