package ru.vuz.schedule.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class JwtUtilTest {

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    public void testGenerateToken() {
        List<String> roles = List.of("ADMIN");
        String token = jwtUtil.generateToken("testuser", roles);

        assertThat(token).isNotNull();
        assertThat(token).isNotEmpty();
    }

    @Test
    public void testExtractUsername() {
        List<String> roles = List.of("USER");
        String token = jwtUtil.generateToken("john", roles);
        String username = jwtUtil.extractUsername(token);

        assertThat(username).isEqualTo("john");
    }

    @Test
    public void testValidateTokenValid() {
        List<String> roles = List.of("ADMIN");
        String token = jwtUtil.generateToken("validuser", roles);
        boolean isValid = jwtUtil.validateToken(token);

        assertThat(isValid).isTrue();
    }

    @Test
    public void testValidateTokenInvalid() {
        boolean isValid = jwtUtil.validateToken("invalid.token.here");

        assertThat(isValid).isFalse();
    }

    @Test
    public void testGetAllClaims() {
        List<String> roles = List.of("ADMIN", "USER");
        String token = jwtUtil.generateToken("claimsuser", roles);
        var claims = jwtUtil.getAllClaims(token);

        assertThat(claims.getSubject()).isEqualTo("claimsuser");
        assertThat(claims.get("roles", List.class)).contains("ADMIN");
    }
}