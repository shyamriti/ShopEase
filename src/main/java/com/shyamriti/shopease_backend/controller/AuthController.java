package com.shyamriti.shopease_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shyamriti.shopease_backend.dto.AuthResponse;
import com.shyamriti.shopease_backend.dto.LoginRequest;
import com.shyamriti.shopease_backend.dto.SignupRequest;
import com.shyamriti.shopease_backend.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        userService.registerUser(request);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
    AuthResponse response = userService.loginUser(request);
    return ResponseEntity.ok(response);
}
}
