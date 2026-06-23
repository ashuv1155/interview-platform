package com.interviewai.interviewai.service;

import com.interviewai.interviewai.dto.StartInterviewRequest;
import com.interviewai.interviewai.dto.StartInterviewResponse;
import com.interviewai.interviewai.entity.Interview;
import com.interviewai.interviewai.entity.Question;
import com.interviewai.interviewai.repository.InterviewRepository;
import com.interviewai.interviewai.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final QuestionRepository questionRepository;

    public InterviewService(InterviewRepository interviewRepository, QuestionRepository questionRepository) {
        this.interviewRepository = interviewRepository;
        this.questionRepository = questionRepository;
    }

    public StartInterviewResponse startInterview(StartInterviewRequest request, String userEmail) {
        Interview interview = new Interview();
        interview.setUserEmail(userEmail);
        interview.setTechnology(request.getTechnology());
        interview = interviewRepository.save(interview);

        List<Question> availableQuestions;
        if (request.getDifficulty() != null && !request.getDifficulty().isEmpty()) {
            availableQuestions = questionRepository.findByTechnologyIgnoreCaseAndDifficultyIgnoreCase(
                    request.getTechnology(), request.getDifficulty());
        } else {
            availableQuestions = questionRepository.findByTechnologyIgnoreCase(request.getTechnology());
        }

        if (availableQuestions.isEmpty()) {
            availableQuestions = questionRepository.findAll();
        }

        Collections.shuffle(availableQuestions);
        List<Question> selectedQuestions = availableQuestions.stream()
                .limit(5)
                .collect(Collectors.toList());

        return new StartInterviewResponse(interview.getId(), selectedQuestions);
    }

    public List<Interview> getInterviewsByUser(String userEmail) {
        return interviewRepository.findByUserEmail(userEmail);
    }
}
