package com.interviewai.interviewai.controller;

import com.interviewai.interviewai.entity.Question;
import com.interviewai.interviewai.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<List<Question>> getQuestions(
            @RequestParam(required = false) String tech,
            @RequestParam(required = false) String difficulty) {
        if (tech != null && difficulty != null) {
            return ResponseEntity.ok(questionService.getQuestionsByTechAndDifficulty(tech, difficulty));
        } else if (tech != null) {
            return ResponseEntity.ok(questionService.getQuestionsByTech(tech));
        } else {
            return ResponseEntity.ok(questionService.getAllQuestions());
        }
    }

    @PostMapping
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        return ResponseEntity.ok(questionService.addQuestion(question));
    }
}
