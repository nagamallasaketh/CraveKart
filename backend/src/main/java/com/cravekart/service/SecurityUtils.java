package com.cravekart.service;

import com.cravekart.entity.User;
import com.cravekart.exception.ResourceNotFoundException;
import com.cravekart.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * Resolves the currently authenticated user from the security context.
 */
@Component
public class SecurityUtils {
    private final UserRepository userRepository;

    public User currentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }

    @java.lang.SuppressWarnings("all")
    public SecurityUtils(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
