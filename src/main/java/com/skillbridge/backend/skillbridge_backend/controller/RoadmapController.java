package com.skillbridge.backend.skillbridge_backend.controller;

import com.skillbridge.backend.skillbridge_backend.dto.RoadmapRequest;
import com.skillbridge.backend.skillbridge_backend.dto.RoadmapResponse;
import com.skillbridge.backend.skillbridge_backend.service.RoadmapService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roadmap")
@RequiredArgsConstructor
public class RoadmapController {

    private final RoadmapService roadmapService;

    @PostMapping
    public RoadmapResponse generate(@RequestBody RoadmapRequest request) {

        String roadmap = roadmapService.generate(request.getRole());

        return new RoadmapResponse(roadmap);
    }
}