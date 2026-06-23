package com.interviewai.interviewai.controller;

import com.interviewai.interviewai.dto.SubmitAnswerRequest;
import com.interviewai.interviewai.entity.Answer;
import com.interviewai.interviewai.service.AnswerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
@CrossOrigin(origins = "*")
public class AnswerController {

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @PostMapping("/save")
    public ResponseEntity<Answer> saveAnswer(@RequestBody SubmitAnswerRequest request) {
        return ResponseEntity.ok(answerService.saveAndEvaluateAnswer(request));
    }

    @GetMapping("/interview/{interviewId}")
    public ResponseEntity<List<Answer>> getAnswersByInterview(@PathVariable Long interviewId) {
        return ResponseEntity.ok(answerService.getAnswersByInterview(interviewId));
    }
}
