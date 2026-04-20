package com.skillbridge.backend.skillbridge_backend.controller;

import com.skillbridge.backend.skillbridge_backend.dto.CompanyRequest;
import com.skillbridge.backend.skillbridge_backend.dto.CompanyResponse;
import com.skillbridge.backend.skillbridge_backend.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping("/resources")
    public CompanyResponse getResources(@RequestBody CompanyRequest request) {
        return companyService.generate(request.getCompany());
    }
}