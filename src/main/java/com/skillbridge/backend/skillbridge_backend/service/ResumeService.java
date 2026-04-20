package com.skillbridge.backend.skillbridge_backend.service;

import com.skillbridge.backend.skillbridge_backend.entity.ResumeAnalysis;
import com.skillbridge.backend.skillbridge_backend.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final GeminiService geminiService;

    public ResumeAnalysis analyzeAndSave(Long userId, String resumeText) {

        GeminiResult result = geminiService.analyzeResume(resumeText);

        ResumeAnalysis analysis = new ResumeAnalysis();
        analysis.setUserId(userId);
        analysis.setResumeText(resumeText);

        // ✅ FIXED
        int score = result.getScore();

        analysis.setScore(score);
        analysis.setSuggestions(result.getSuggestions());

        // 🔥 LEVEL LOGIC
        String level = calculateLevel(score);
        analysis.setLevel(level);

        return resumeRepository.save(analysis);
    }

    public ResumeAnalysis getByUser(Long userId) {
        return resumeRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No resume found"));
    }

    // 🔥 ADD THIS METHOD
    private String calculateLevel(int score) {
        if (score <= 40) return "Beginner";
        else if (score <= 70) return "Intermediate";
        else return "Expert";
    }
}