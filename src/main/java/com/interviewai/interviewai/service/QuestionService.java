package com.interviewai.interviewai.service;

import com.interviewai.interviewai.entity.Question;
import com.interviewai.interviewai.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Question addQuestion(Question question) {
        return questionRepository.save(question);
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionsByTech(String tech) {
        return questionRepository.findByTechnologyIgnoreCase(tech);
    }

    public List<Question> getQuestionsByTechAndDifficulty(String tech, String difficulty) {
        return questionRepository.findByTechnologyIgnoreCaseAndDifficultyIgnoreCase(tech, difficulty);
    }
}
