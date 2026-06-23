package com.interviewai.interviewai.controller;

import com.interviewai.interviewai.entity.Result;
import com.interviewai.interviewai.service.ResultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping("/{interviewId}")
    public ResponseEntity<Result> getResult(@PathVariable Long interviewId) {
        return ResponseEntity.ok(resultService.getOrCalculateResult(interviewId));
    }
}
