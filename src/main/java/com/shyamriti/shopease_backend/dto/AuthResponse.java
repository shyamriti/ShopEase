package com.shyamriti.shopease_backend.dto;

import com.shyamriti.shopease_backend.model.Role;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String email;
    private Role role;

    public AuthResponse(String token, String email, Role role) {
        this.token = token;
        this.email = email;
        this.role = role;
    }
}

