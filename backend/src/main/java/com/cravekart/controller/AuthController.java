package com.cravekart.controller;

import com.cravekart.dto.AuthResponse;
import com.cravekart.dto.LoginRequest;
import com.cravekart.dto.RegisterRequest;
import com.cravekart.service.AuthService;
import com.cravekart.service.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final SecurityUtils securityUtils;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    /**
     * Returns the caller's profile — handy for refreshing auth state on page load.
     */
    @GetMapping("/me")
    public ResponseEntity<AuthResponse> me() {
        return ResponseEntity.ok(authService.me(securityUtils.currentUser()));
    }

    @java.lang.SuppressWarnings("all")
    public AuthController(final AuthService authService, final SecurityUtils securityUtils) {
        this.authService = authService;
        this.securityUtils = securityUtils;
    }
}
