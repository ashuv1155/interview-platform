package com.interviewai.interviewai.repository;

import com.interviewai.interviewai.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByTechnologyIgnoreCase(String technology);
    List<Question> findByTechnologyIgnoreCaseAndDifficultyIgnoreCase(String technology, String difficulty);
}
