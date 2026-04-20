package com.skillbridge.backend.skillbridge_backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillbridge.backend.skillbridge_backend.dto.CompanyResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Map;
import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    // =========================================
    // 🔥 COMMON GEMINI CALL
    // =========================================
    private String callGemini(String prompt) {

       String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;
        Map<String, Object> body = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                Map.of("text", prompt)
                        })
                }
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Object> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, entity, String.class);

            JsonNode root = mapper.readTree(response.getBody());

            return root
                    .path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "{}"; // ✅ NEVER CRASH
        }
    }

    // =========================================
    // 🔥 RESUME
    // =========================================
    public GeminiResult analyzeResume(String resumeText) {

    try {

        String prompt = """
        Return ONLY JSON.

        {
          "score": number,
          "suggestions": "max 500 words"
        }

        Analyze this resume:
        """ + resumeText;

        String text = callGemini(prompt);

        System.out.println("AI RAW: " + text); // 🔥 DEBUG

        String clean = extractJson(text);

        JsonNode json = mapper.readTree(clean);

        GeminiResult result = new GeminiResult();
        result.setScore(json.path("score").asInt(50));
        result.setSuggestions(json.path("suggestions").asText("Improve resume"));

        return result;

    } catch (Exception e) {
        e.printStackTrace();

        return new GeminiResult(50, "AI failed. Try again.");
    }
}

    // =========================================
    // 🔥 ROADMAP
    // =========================================
    public String generateRoadmap(String role) {

        try {
            return callGemini("Create 4 week roadmap for " + role);
        } catch (Exception e) {
            return "Week 1:\n- Basics\nWeek 2:\n- Practice\nWeek 3:\n- Projects\nWeek 4:\n- Interview Prep";
        }
    }

    // =========================================
    // 🔥 COMPANY PREP
    // =========================================
    public CompanyResponse getCompanyPrep(String company) {

    String prompt = """
    Return ONLY valid JSON. No explanation. No markdown.

    {
      "round1": ["15 HR or aptitude questions"],
      "coding": ["15 coding interview questions"],
      "technical": ["15 technical interview questions"]
    }

    Company: """ + company;

    try {
        String text = callGemini(prompt);

        System.out.println("AI RAW: " + text); // DEBUG

        String clean = extractJson(text);

        JsonNode json = mapper.readTree(clean);

        return new CompanyResponse(
                safeList(json, "round1"),
                safeList(json, "coding"),
                safeList(json, "technical")
        );

    } catch (Exception e) {
        e.printStackTrace();

        return new CompanyResponse(
                List.of("HR question unavailable"),
                List.of("Coding unavailable"),
                List.of("Technical unavailable")
        );
    }
}

    // =========================================
    // 🔥 SAFE JSON CLEAN
    // =========================================
    private String extractJson(String text) {

        try {
            String clean = text
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            int start = clean.indexOf("{");
            int end = clean.lastIndexOf("}");

            if (start == -1 || end == -1) return "{}";

            return clean.substring(start, end + 1);

        } catch (Exception e) {
            return "{}";
        }
    }

    // =========================================
    // 🔥 SAFE LIST
    // =========================================
    private List<String> safeList(JsonNode json, String key) {

        try {
            if (json.has(key) && json.get(key).isArray()) {
                return mapper.convertValue(json.get(key), List.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return List.of("No data available");
    }
}