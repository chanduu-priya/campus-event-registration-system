package com.campus.event.auth.service;

import com.campus.event.auth.dto.RegisterRequest;
import com.campus.event.auth.entity.User;
import com.campus.event.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;

    public String saveUser(RegisterRequest request) {
        if (repository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        String role = request.getRole() != null ? request.getRole().toUpperCase() : "STUDENT";
        if(!role.equals("ADMIN") && !role.equals("ORGANIZER")) {
            role = "STUDENT";
        }
        user.setRole(role);
        
        repository.save(user);
        return "User saved successfully";
    }

    public String generateToken(String username) {
        Optional<User> user = repository.findByUsername(username);
        if(user.isPresent()) {
            return jwtService.generateToken(username, user.get().getRole());
        }
        throw new RuntimeException("User not found");
    }

    public void validateToken(String token) {
        jwtService.validateToken(token);
    }
}
