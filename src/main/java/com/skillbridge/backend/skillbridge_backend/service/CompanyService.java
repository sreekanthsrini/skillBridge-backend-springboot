package com.skillbridge.backend.skillbridge_backend.service;

import com.skillbridge.backend.skillbridge_backend.dto.CompanyResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final GeminiService geminiService;

    public CompanyResponse generate(String company) {
        return geminiService.getCompanyPrep(company);
    }
}