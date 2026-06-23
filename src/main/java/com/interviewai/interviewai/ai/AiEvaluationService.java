package com.interviewai.interviewai.ai;

import com.interviewai.interviewai.dto.EvaluationResult;

public interface AiEvaluationService {
    EvaluationResult evaluateAnswer(String questionText, String answerText);
}
