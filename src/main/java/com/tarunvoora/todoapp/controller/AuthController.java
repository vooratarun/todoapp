package com.tarunvoora.todoapp.controller;


import com.tarunvoora.todoapp.dto.AuthRequest;
import com.tarunvoora.todoapp.dto.AuthResponse;
import com.tarunvoora.todoapp.dto.RegisterRequest;
import com.tarunvoora.todoapp.model.User;
import com.tarunvoora.todoapp.repository.UserRepository;
import com.tarunvoora.todoapp.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;


    public AuthController(UserRepository repo, PasswordEncoder encoder, JwtUtil jwtUtil, AuthenticationManager authManager) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
        this.authManager = authManager;
    }


    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (repo.existsByUsername(req.getUsername())) {
            return ResponseEntity.badRequest().body("username already taken");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(encoder.encode(req.getPassword()));
//        u.setRoles(Set.of("ROLE_USER"));
        repo.save(u);
        return ResponseEntity.ok("registered");
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
            var user = repo.findByUsername(req.getUsername()).orElseThrow();
            String jwt = jwtUtil.generateToken(user.getUsername());
            return ResponseEntity.ok(new AuthResponse(jwt));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("invalid credentials");
        }
    }
}
