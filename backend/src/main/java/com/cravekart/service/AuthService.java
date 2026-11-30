package com.cravekart.service;

import com.cravekart.dto.AuthResponse;
import com.cravekart.dto.LoginRequest;
import com.cravekart.dto.RegisterRequest;
import com.cravekart.entity.Role;
import com.cravekart.entity.User;
import com.cravekart.exception.BadRequestException;
import com.cravekart.exception.ResourceNotFoundException;
import com.cravekart.repository.UserRepository;
import com.cravekart.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("An account with this email already exists");
        }
        User user = User.builder().name(request.name()).email(request.email()).passwordHash(passwordEncoder.encode(request.password())).role(Role.CUSTOMER).phone(request.phone()).address(request.address()).build();
        user = userRepository.save(user);
        return toResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        // Throws on bad credentials (handled as 401 by the entry point / 403 mapping).
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return toResponse(user);
    }

    public AuthResponse me(User user) {
        return toResponse(user);
    }

    private AuthResponse toResponse(User user) {
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return new AuthResponse(token, user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    @java.lang.SuppressWarnings("all")
    public AuthService(final UserRepository userRepository, final PasswordEncoder passwordEncoder, final JwtUtil jwtUtil, final AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }
}
