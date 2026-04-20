package com.skillbridge.backend.skillbridge_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CompanyResponse {

    private List<String> round1;
    private List<String> coding;
    private List<String> technical;
}