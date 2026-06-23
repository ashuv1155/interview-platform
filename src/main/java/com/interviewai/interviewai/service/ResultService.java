package com.interviewai.interviewai.service;

import com.interviewai.interviewai.entity.Answer;
import com.interviewai.interviewai.entity.Interview;
import com.interviewai.interviewai.entity.Result;
import com.interviewai.interviewai.repository.AnswerRepository;
import com.interviewai.interviewai.repository.InterviewRepository;
import com.interviewai.interviewai.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ResultService {

    private final ResultRepository resultRepository;
    private final AnswerRepository answerRepository;
    private final InterviewRepository interviewRepository;

    public ResultService(ResultRepository resultRepository,
                         AnswerRepository answerRepository,
                         InterviewRepository interviewRepository) {
        this.resultRepository = resultRepository;
        this.answerRepository = answerRepository;
        this.interviewRepository = interviewRepository;
    }

    public Result getOrCalculateResult(Long interviewId) {
        Optional<Result> existingResult = resultRepository.findByInterviewId(interviewId);
        if (existingResult.isPresent()) {
            return existingResult.get();
        }

        List<Answer> answers = answerRepository.findByInterviewId(interviewId);
        if (answers.isEmpty()) {
            throw new RuntimeException("No answers submitted for this interview yet.");
        }

        int totalPointsObtained = 0;
        int maxPointsPossible = answers.size() * 10;

        for (Answer ans : answers) {
            totalPointsObtained += ans.getScore();
        }

        double percentage = ((double) totalPointsObtained / maxPointsPossible) * 100;
        int totalScore = (int) Math.round(percentage);

        String grade;
        String feedback;

        if (totalScore >= 90) {
            grade = "A";
            feedback = "Outstanding performance! Demonstrated strong technical depth, clear communication, and precise accuracy across all questions.";
        } else if (totalScore >= 80) {
            grade = "B";
            feedback = "Great job! Strong developer skills. Showed good understanding, though some topics could benefit from slight syntax or architecture details.";
        } else if (totalScore >= 70) {
            grade = "C";
            feedback = "Solid baseline knowledge. Understands core concepts, but missed key pillars or details on advanced queries/APIs.";
        } else if (totalScore >= 60) {
            grade = "D";
            feedback = "Needs improvement. Review core engineering documentation, practice DSA complexity analysis, and refine practical coding skills.";
        } else {
            grade = "F";
            feedback = "Unsatisfactory. Significant gaps in basic concept mappings. We recommend studying foundations before re-attempting.";
        }

        Result result = new Result();
        result.setInterviewId(interviewId);
        result.setTotalScore(totalScore);
        result.setGrade(grade);
        result.setOverallFeedback(feedback);
        result = resultRepository.save(result);

        Optional<Interview> interviewOpt = interviewRepository.findById(interviewId);
        if (interviewOpt.isPresent()) {
            Interview interview = interviewOpt.get();
            interview.setStatus("COMPLETED");
            interview.setEndTime(LocalDateTime.now());
            interviewRepository.save(interview);
        }

        return result;
    }
}
