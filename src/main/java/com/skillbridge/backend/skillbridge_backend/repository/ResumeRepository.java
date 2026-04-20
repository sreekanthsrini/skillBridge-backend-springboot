package com.skillbridge.backend.skillbridge_backend.repository;

import com.skillbridge.backend.skillbridge_backend.entity.ResumeAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<ResumeAnalysis, Long> {
    Optional<ResumeAnalysis> findByUserId(Long userId);
}