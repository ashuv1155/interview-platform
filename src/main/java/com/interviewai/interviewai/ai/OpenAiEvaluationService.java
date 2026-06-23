package com.interviewai.interviewai.ai;

import com.interviewai.interviewai.dto.EvaluationResult;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Primary
public class OpenAiEvaluationService implements AiEvaluationService {

    private final AiEvaluationService mockEvaluator;
    private final RestTemplate restTemplate;

    @Value("${openai.api-key:}")
    private String apiKey;

    public OpenAiEvaluationService(
            @Qualifier("mockAiEvaluationService") AiEvaluationService mockEvaluator) {
        this.mockEvaluator = mockEvaluator;
        this.restTemplate = new RestTemplate();
    }

    @Override
    public EvaluationResult evaluateAnswer(String questionText, String answerText) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return mockEvaluator.evaluateAnswer(questionText, answerText);
        }

        try {
            String url = "https://api.openai.com/v1/chat/completions";
            
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "gpt-3.5-turbo");
            
            Map<String, String> systemMessage = new HashMap<>();
            systemMessage.put("role", "system");
            systemMessage.put("content", "You are an expert technical interviewer. Evaluate the candidate's answer based on the question. Return a JSON object with only two fields: 'score' (an integer from 1 to 10 evaluating accuracy, clarity, and depth) and 'feedback' (a string of concise, high-value, constructive feedback). Do not return any other text or markdown formatting outside of raw JSON.");
            
            Map<String, String> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", "Question: " + questionText + "\nAnswer: " + answerText);
            
            requestBody.put("messages", List.of(systemMessage, userMessage));
            requestBody.put("temperature", 0.3);
            
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey);
            
            org.springframework.http.HttpEntity<Map<String, Object>> entity = new org.springframework.http.HttpEntity<>(requestBody, headers);
            
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.postForObject(url, entity, Map.class);
            if (response != null && response.containsKey("choices")) {
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> choice = choices.get(0);
                    @SuppressWarnings("unchecked")
                    Map<String, Object> message = (Map<String, Object>) choice.get("message");
                    String content = (String) message.get("content");
                    
                    return parseOpenAiResponse(content);
                }
            }
        } catch (Exception e) {
            System.err.println("OpenAI API call failed, falling back to mock evaluator: " + e.getMessage());
        }
        
        return mockEvaluator.evaluateAnswer(questionText, answerText);
    }
    
    @SuppressWarnings("unchecked")
    private EvaluationResult parseOpenAiResponse(String content) {
        try {
            String json = content.trim();
            if (json.startsWith("```")) {
                json = json.replaceAll("```json|```", "").trim();
            }
            
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            Map<String, Object> parsed = mapper.readValue(json, Map.class);
            
            Object scoreObj = parsed.get("score");
            Integer score = 5;
            if (scoreObj instanceof Number) {
                score = ((Number) scoreObj).intValue();
            } else if (scoreObj instanceof String) {
                score = Integer.parseInt((String) scoreObj);
            }
            
            String feedback = (String) parsed.get("feedback");
            return new EvaluationResult(score, feedback != null ? feedback : "Evaluation completed successfully.");
        } catch (Exception e) {
            return new EvaluationResult(7, "Failed to parse OpenAI response schema. Content: " + content);
        }
    }
}
