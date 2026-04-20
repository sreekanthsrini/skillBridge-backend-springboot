package com.skillbridge.backend.skillbridge_backend.controller;

import com.skillbridge.backend.skillbridge_backend.entity.ResumeAnalysis;
import com.skillbridge.backend.skillbridge_backend.service.ResumeService;

import lombok.RequiredArgsConstructor;

import org.apache.tika.Tika;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    // ✅ FILE UPLOAD API
    @PostMapping("/upload")
    public ResumeAnalysis uploadResume(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) throws Exception {

        // 🔥 Extract text from PDF/DOC
        Tika tika = new Tika();
        String content = tika.parseToString(file.getInputStream());

        // 🔐 Get logged-in user
        String email = authentication.getName();

        // ❗ TEMP (we fix later)
        Long userId = 1L;

        return resumeService.analyzeAndSave(userId, content);
    }

    // ✅ GET LAST ANALYSIS
    @GetMapping
    public ResumeAnalysis getResume(Authentication authentication) {

        Long userId = 1L;

        return resumeService.getByUser(userId);
    }
}