package com.interviewai.interviewai.dto;

import com.interviewai.interviewai.entity.Question;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class StartInterviewResponse {
    private Long interviewId;
    private List<Question> questions;
}
