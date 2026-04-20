package com.skillbridge.backend.skillbridge_backend.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeminiResult {
    private int score;
    private String suggestions;
}