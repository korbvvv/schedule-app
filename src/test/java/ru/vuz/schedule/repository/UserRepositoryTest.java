package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        userRepository.deleteAll();
    }

    @Test
    public void testSaveUser() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");
        user.setEmail("test@example.com");
        user.setFullName("Test User");

        User saved = userRepository.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getUsername()).isEqualTo("testuser");
    }

    @Test
    public void testFindByUsername() {
        User user = new User();
        user.setUsername("john");
        user.setPassword("pass123");
        user.setEmail("john@example.com");
        userRepository.save(user);

        User found = userRepository.findByUsername("john").orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getUsername()).isEqualTo("john");
    }

    @Test
    public void testFindAllUsers() {
        User user1 = new User();
        user1.setUsername("user1");
        user1.setPassword("pass");
        userRepository.save(user1);

        User user2 = new User();
        user2.setUsername("user2");
        user2.setPassword("pass");
        userRepository.save(user2);

        assertThat(userRepository.findAll()).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    public void testUpdateUser() {
        User user = new User();
        user.setUsername("updateUser");
        user.setPassword("pass");
        User saved = userRepository.save(user);

        saved.setUsername("updated");
        User updated = userRepository.save(saved);

        assertThat(updated.getUsername()).isEqualTo("updated");
    }

    @Test
    public void testDeleteUser() {
        User user = new User();
        user.setUsername("deleteUser");
        user.setPassword("pass");
        User saved = userRepository.save(user);

        userRepository.deleteById(saved.getId());

        assertThat(userRepository.findById(saved.getId())).isEmpty();
    }
}