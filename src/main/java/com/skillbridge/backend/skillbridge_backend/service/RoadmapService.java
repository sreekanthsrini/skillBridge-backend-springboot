package com.skillbridge.backend.skillbridge_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoadmapService {

    private final GeminiService geminiService;

    public String generate(String role) {
        return geminiService.generateRoadmap(role);
    }
}