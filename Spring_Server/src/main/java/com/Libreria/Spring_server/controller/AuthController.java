package com.Libreria.Spring_server.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.Libreria.Spring_server.model.RoleName;
import com.Libreria.Spring_server.model.User;
import com.Libreria.Spring_server.payload.*;
import com.Libreria.Spring_server.repository.UserRepository;
import com.Libreria.Spring_server.service.JwtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwt;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder,
                          AuthenticationManager authManager, JwtService jwt) {
        this.userRepo = userRepo; 
        this.encoder = encoder; 
        this.authManager = authManager; 
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        if (userRepo.existsByUsername(req.username()))
            return ResponseEntity.badRequest().body("Username ya existe");

        var u = new User();
        u.setUsername(req.username());
        u.setPassword(encoder.encode(req.password()));
        u.getRoles().add(req.admin() ? RoleName.ROLE_ADMIN : RoleName.ROLE_USER);
        userRepo.save(u);

        var token = jwt.generateToken(u.getUsername(), u.getRoles());
        return ResponseEntity.ok(new AuthResponse(token, u.getUsername(), u.getRoles()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.username(), req.password())
        );
        var u = userRepo.findByUsername(req.username()).orElseThrow();
        var token = jwt.generateToken(u.getUsername(), u.getRoles());
        return ResponseEntity.ok(new AuthResponse(token, u.getUsername(), u.getRoles()));
    }
}
