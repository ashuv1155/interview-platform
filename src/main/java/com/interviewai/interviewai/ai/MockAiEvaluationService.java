package com.interviewai.interviewai.ai;

import com.interviewai.interviewai.dto.EvaluationResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("mockAiEvaluationService")
public class MockAiEvaluationService implements AiEvaluationService {

    @Override
    public EvaluationResult evaluateAnswer(String questionText, String answerText) {
        if (answerText == null || answerText.trim().isEmpty()) {
            return new EvaluationResult(0, "No answer was provided. Accuracy: 0/10, Depth: 0/10, Clarity: 0/10.");
        }

        int score = 4; // base score for writing something
        List<String> feedbackPoints = new ArrayList<>();

        int length = answerText.length();
        if (length > 150) {
            score += 2;
            feedbackPoints.add("Good depth and detail in your response.");
        } else if (length > 60) {
            score += 1;
            feedbackPoints.add("Response length is moderate but could benefit from more detailed examples.");
        } else {
            score -= 1;
            feedbackPoints.add("The answer is very brief. Try to elaborate on concepts, architectures, or code examples.");
        }

        String lowerAnswer = answerText.toLowerCase();
        String lowerQuestion = questionText.toLowerCase();

        boolean hasKeywords = false;
        if (lowerQuestion.contains("oops") || lowerQuestion.contains("pillar")) {
            if (lowerAnswer.contains("encapsulation") || lowerAnswer.contains("inheritance") ||
                lowerAnswer.contains("polymorphism") || lowerAnswer.contains("abstraction")) {
                score += 2;
                feedbackPoints.add("Correctly identified key OOP pillars.");
                hasKeywords = true;
            }
        } else if (lowerQuestion.contains("dependency injection") || lowerQuestion.contains("ioc")) {
            if (lowerAnswer.contains("loose coupling") || lowerAnswer.contains("autowire") ||
                lowerAnswer.contains("constructor") || lowerAnswer.contains("setter") || lowerAnswer.contains("container")) {
                score += 2;
                feedbackPoints.add("Demonstrated correct understanding of dependency wiring and control inversion.");
                hasKeywords = true;
            }
        } else if (lowerQuestion.contains("security") || lowerQuestion.contains("jwt")) {
            if (lowerAnswer.contains("token") || lowerAnswer.contains("filter") ||
                lowerAnswer.contains("stateless") || lowerAnswer.contains("claims") || lowerAnswer.contains("header")) {
                score += 2;
                feedbackPoints.add("Accurately explained token structure or security filtering flow.");
                hasKeywords = true;
            }
        } else if (lowerQuestion.contains("react") || lowerQuestion.contains("hook")) {
            if (lowerAnswer.contains("state") || lowerAnswer.contains("render") ||
                lowerAnswer.contains("effect") || lowerAnswer.contains("dom") || lowerAnswer.contains("component")) {
                score += 2;
                feedbackPoints.add("Showed solid understanding of React render triggers and hooks lifecycle.");
                hasKeywords = true;
            }
        } else if (lowerQuestion.contains("dsa") || lowerQuestion.contains("complexity") || lowerQuestion.contains("search") || lowerQuestion.contains("sort")) {
            if (lowerAnswer.contains("time complexity") || lowerAnswer.contains("space complexity") ||
                lowerAnswer.contains("big o") || lowerAnswer.contains("binary") || lowerAnswer.contains("pointer")) {
                score += 2;
                feedbackPoints.add("Analyzed algorithmic complexity appropriately.");
                hasKeywords = true;
            }
        }

        if (!hasKeywords && length > 100) {
            if (lowerAnswer.contains("example") || lowerAnswer.contains("instance") || lowerAnswer.contains("method") || lowerAnswer.contains("class") || lowerAnswer.contains("function")) {
                score += 1;
                feedbackPoints.add("Nice usage of clear descriptions and concrete concept mapping.");
            }
        }

        score = Math.max(1, Math.min(10, score));

        if (score >= 8) {
            feedbackPoints.add("Excellent answer showing deep technical clarity.");
        } else if (score >= 5) {
            feedbackPoints.add("Good baseline understanding. Try adding real-world applications or syntax details to get a higher score.");
        } else {
            feedbackPoints.add("Answer lacks necessary details or context. Revise core documentation on the topic.");
        }

        String finalFeedback = String.join(" ", feedbackPoints);
        return new EvaluationResult(score, finalFeedback);
    }
}
