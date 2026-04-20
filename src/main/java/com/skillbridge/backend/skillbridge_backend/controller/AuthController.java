package com.skillbridge.backend.skillbridge_backend.controller;

import com.skillbridge.backend.skillbridge_backend.dto.AuthResponse;
import com.skillbridge.backend.skillbridge_backend.dto.LoginRequest;
import com.skillbridge.backend.skillbridge_backend.dto.RegisterRequest;
import com.skillbridge.backend.skillbridge_backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.skillbridge.backend.skillbridge_backend.response.ApiResponse;
import com.skillbridge.backend.skillbridge_backend.dto.UserResponse;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Adjust for production
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(Authentication authentication) {

    String email = authentication.getName();

    UserResponse user = authService.getCurrentUser(email);

    return ResponseEntity.ok(
            new ApiResponse<>(true, "User fetched successfully", user)
    );
}
}
