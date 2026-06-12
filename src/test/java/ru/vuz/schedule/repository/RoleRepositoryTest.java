package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    public void setUp() {
        roleRepository.deleteAll();
    }

    @Test
    public void testSaveRole() {
        Role role = new Role("ROLE_USER");
        Role saved = roleRepository.save(role);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("ROLE_USER");
    }

    @Test
    public void testFindByName() {
        Role role = new Role("ROLE_ADMIN");
        roleRepository.save(role);

        Role found = roleRepository.findByName("ROLE_ADMIN").orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("ROLE_ADMIN");
    }

    @Test
    public void testExistsByName() {
        Role role = new Role("ROLE_MODERATOR");
        roleRepository.save(role);

        boolean exists = roleRepository.existsByName("ROLE_MODERATOR");
        boolean notExists = roleRepository.existsByName("ROLE_GHOST");

        assertThat(exists).isTrue();
        assertThat(notExists).isFalse();
    }

    @Test
    public void testFindAllRoles() {
        roleRepository.save(new Role("ROLE_1"));
        roleRepository.save(new Role("ROLE_2"));

        assertThat(roleRepository.findAll()).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    public void testDeleteRole() {
        Role role = new Role("ROLE_DELETE");
        Role saved = roleRepository.save(role);

        roleRepository.deleteById(saved.getId());

        assertThat(roleRepository.findById(saved.getId())).isEmpty();
    }
}