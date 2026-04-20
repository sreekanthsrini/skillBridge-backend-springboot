package com.skillbridge.backend.skillbridge_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String role;

    private int score;       // 🔥 NEW
    private String level;    // 🔥 NEW
}