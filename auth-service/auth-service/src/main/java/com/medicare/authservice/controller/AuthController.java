
package com.medicare.authservice.controller;

import com.medicare.authservice.model.AppUser;
import com.medicare.authservice.repo.AppUserRepository;
import com.medicare.authservice.security.JwtUtil;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    public AuthController(
            AppUserRepository repo,
            PasswordEncoder encoder,
            JwtUtil jwt) {

        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    // PATIENT registration
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AppUser user) {

        if (user.getUsername() == null
                || user.getUsername().isBlank()
                || user.getPassword() == null
                || user.getPassword().length() < 6) {

            return ResponseEntity.badRequest().body(
                    Map.of("error",
                            "Username required; password must be at least 6 characters"));
        }

        if (repo.findByUsername(user.getUsername()).isPresent()) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", "Username already exists"));
        }

        user.setPassword(encoder.encode(user.getPassword()));

        // Public registration always creates PATIENT
        user.setRole("PATIENT");

        repo.save(user);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Registered successfully",
                        "username", user.getUsername()
                )
        );
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {

        AppUser user = repo.findByUsername(body.get("username"))
                .orElse(null);

        if (user == null
                || body.get("password") == null
                || !encoder.matches(
                        body.get("password"),
                        user.getPassword())) {

            return ResponseEntity.status(401).body(
                    Map.of("error", "Invalid username or password"));
        }

        String token = jwt.generate(
                user.getUsername(),
                user.getRole()
        );

        return ResponseEntity.ok(
                Map.of(
                        "token", token,
                        "tokenType", "Bearer",
                        "role", user.getRole()
                )
        );
    }
}
