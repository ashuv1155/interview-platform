package com.interviewai.interviewai.controller;

import com.interviewai.interviewai.dto.StartInterviewRequest;
import com.interviewai.interviewai.dto.StartInterviewResponse;
import com.interviewai.interviewai.entity.Interview;
import com.interviewai.interviewai.service.InterviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@CrossOrigin(origins = "*")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/start")
    public ResponseEntity<StartInterviewResponse> startInterview(
            @RequestBody StartInterviewRequest request,
            Principal principal) {
        String email = principal.getName();
        return ResponseEntity.ok(interviewService.startInterview(request, email));
    }

    @GetMapping("/history")
    public ResponseEntity<List<Interview>> getHistory(Principal principal) {
        String email = principal.getName();
        return ResponseEntity.ok(interviewService.getInterviewsByUser(email));
    }
}
