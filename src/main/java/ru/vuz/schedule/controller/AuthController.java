package ru.vuz.schedule.controller;

import ru.vuz.schedule.dto.AuthRequest;
import ru.vuz.schedule.security.JwtUtil;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        if ("admin".equals(request.getUsername()) && "admin123".equals(request.getPassword())) {
            List<String> roles = List.of("ADMIN");
            return jwtUtil.generateToken(request.getUsername(), roles);
        }
        throw new RuntimeException("Invalid credentials");
    }
}