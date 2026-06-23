package com.interviewai.interviewai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "interview_id", nullable = false, unique = true)
    private Long interviewId;

    @Column(name = "total_score", nullable = false)
    private Integer totalScore; // Sum of scores or average scaled to 100

    @Column(nullable = false)
    private String grade; // A, B, C, D, F

    @Column(name = "overall_feedback", nullable = false, length = 1000)
    private String overallFeedback;
}
