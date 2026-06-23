package com.interviewai.interviewai.repository;

import com.interviewai.interviewai.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    Optional<Result> findByInterviewId(Long interviewId);
}
