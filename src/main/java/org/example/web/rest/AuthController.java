package org.example.web.rest;

import org.example.domain.Role;
import org.example.domain.User;
import org.example.infrastructure.persistance.UserJpaRepository;
import org.example.infrastructure.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserJpaRepository users;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JwtUtil jwtUtil, UserJpaRepository users, PasswordEncoder passwordEncoder) {
        this.jwtUtil = jwtUtil;
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {
        if (users.existsById(request.username())) {
            return ResponseEntity.badRequest().body(Map.of("error", "User already exists"));
        }
        User user = new User(request.username(),
                passwordEncoder.encode(request.password()), Role.USER);
        users.save(user);
        return ResponseEntity.ok(Map.of(
                "token", jwtUtil.generateToken(user.getUsername(), user.getRole().name()),
                "role", user.getRole().name(),
                "username", user.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return users.findByUsername(request.username())
                .filter(u -> passwordEncoder.matches(request.password(), u.getPassword()))
                .map(u -> ResponseEntity.ok(Map.of(
                        "token", jwtUtil.generateToken(u.getUsername(), u.getRole().name()),
                        "role", u.getRole().name(),
                        "username", u.getUsername())))
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }

    public record LoginRequest(String username, String password) {}
}