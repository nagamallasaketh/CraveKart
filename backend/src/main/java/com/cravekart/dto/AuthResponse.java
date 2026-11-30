package com.cravekart.dto;

import com.cravekart.entity.Role;

public record AuthResponse(String token, Long id, String name, String email, Role role) {
}
