package com.skillbridge.backend.skillbridge_backend.service;

import com.skillbridge.backend.skillbridge_backend.dto.AuthResponse;
import com.skillbridge.backend.skillbridge_backend.dto.LoginRequest;
import com.skillbridge.backend.skillbridge_backend.dto.RegisterRequest;
import com.skillbridge.backend.skillbridge_backend.dto.UserResponse;
import com.skillbridge.backend.skillbridge_backend.entity.User;
import com.skillbridge.backend.skillbridge_backend.entity.Level; // 🔥 NEW
import com.skillbridge.backend.skillbridge_backend.exception.CustomException;
import com.skillbridge.backend.skillbridge_backend.repository.UserRepository;
import com.skillbridge.backend.skillbridge_backend.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    // 🔥 REGISTER
    public AuthResponse register(RegisterRequest request) {

        // ❗ Check if user exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new CustomException("Email already exists", HttpStatus.BAD_REQUEST);
        }

        // ✅ Create user
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 🔥 IMPORTANT: default values
        user.setScore(0);
        user.setLevel(Level.BEGINNER);

        user = userRepository.save(user);

        // 🔐 Generate token
        String token = jwtUtil.generateToken(
                userDetailsService.loadUserByUsername(user.getEmail())
        );

        return new AuthResponse(token, user.getId(), user.getName());
    }

    // 🔥 LOGIN
    public AuthResponse login(LoginRequest request) {

        // 🔐 Authenticate
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // 🔑 Generate token
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getEmail());

        String token = jwtUtil.generateToken(userDetails);

        // 👤 Get user
        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("User not found", HttpStatus.NOT_FOUND));

        return new AuthResponse(token, user.getId(), user.getName());
    }

    // 🔥 GET CURRENT USER (/me)
    public UserResponse getCurrentUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new CustomException("User not found", HttpStatus.NOT_FOUND)
                );

        // ✅ UPDATED RESPONSE (VERY IMPORTANT)
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name(),
                user.getScore(),                 // 🔥 NEW
                user.getLevel().name()           // 🔥 NEW
        );
    }
}