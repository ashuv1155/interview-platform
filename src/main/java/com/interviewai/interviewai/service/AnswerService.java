package com.interviewai.interviewai.service;

import com.interviewai.interviewai.ai.AiEvaluationService;
import com.interviewai.interviewai.dto.EvaluationResult;
import com.interviewai.interviewai.dto.SubmitAnswerRequest;
import com.interviewai.interviewai.entity.Answer;
import com.interviewai.interviewai.entity.Question;
import com.interviewai.interviewai.repository.AnswerRepository;
import com.interviewai.interviewai.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final AiEvaluationService aiEvaluationService;

    public AnswerService(AnswerRepository answerRepository,
                         QuestionRepository questionRepository,
                         AiEvaluationService aiEvaluationService) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.aiEvaluationService = aiEvaluationService;
    }

    public Answer saveAndEvaluateAnswer(SubmitAnswerRequest request) {
        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + request.getQuestionId()));

        EvaluationResult evaluation = aiEvaluationService.evaluateAnswer(
                question.getQuestionText(),
                request.getAnswerText()
        );

        Answer answer = new Answer();
        answer.setInterviewId(request.getInterviewId());
        answer.setQuestionId(request.getQuestionId());
        answer.setAnswerText(request.getAnswerText());
        answer.setScore(evaluation.getScore());
        answer.setFeedback(evaluation.getFeedback());

        return answerRepository.save(answer);
    }

    public List<Answer> getAnswersByInterview(Long interviewId) {
        return answerRepository.findByInterviewId(interviewId);
    }
}
