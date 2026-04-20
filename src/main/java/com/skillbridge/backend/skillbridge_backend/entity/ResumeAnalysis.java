package com.skillbridge.backend.skillbridge_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resume_analysis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Column(columnDefinition = "LONGTEXT")
    private String resumeText;

    private int score;

    // 🔥 NEW FIELD
    private String level;

    @Column(columnDefinition = "LONGTEXT")
    private String suggestions;

    @Column(updatable = false)
    private String createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = java.time.LocalDateTime.now().toString();
    }
}