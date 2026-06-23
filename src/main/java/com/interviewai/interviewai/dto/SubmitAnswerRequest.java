package com.interviewai.interviewai.dto;

import lombok.Data;

@Data
public class SubmitAnswerRequest {
    private Long interviewId;
    private Long questionId;
    private String answerText;
}
