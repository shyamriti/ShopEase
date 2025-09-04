package com.shyamriti.shopease_backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shyamriti.shopease_backend.dto.AuthResponse;
import com.shyamriti.shopease_backend.dto.LoginRequest;
import com.shyamriti.shopease_backend.dto.SignupRequest;
import com.shyamriti.shopease_backend.model.Role;
import com.shyamriti.shopease_backend.model.UserModel;
import com.shyamriti.shopease_backend.repository.UserRepository;
import com.shyamriti.shopease_backend.security.JwtUtil;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public UserModel registerUser(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already in use!");
        }

        UserModel user = new UserModel();
        user.setUserName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // hash password
        user.setRole(Role.Admin);

        return userRepository.save(user);
    }

    public AuthResponse loginUser(LoginRequest request){
      UserModel user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
      
//       System.out.println("Raw password: " + request.getPassword());
// System.out.println("Hashed password from DB: " + user.getPassword());
// System.out.println("Matches? " + passwordEncoder.matches(request.getPassword(), user.getPassword()));


      if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
    return new AuthResponse(token, user.getEmail(), user.getRole());
    }
}

