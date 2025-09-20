package com.tayatu.QuizMicroservice.repo;

import com.tayatu.QuizMicroservice.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository  extends JpaRepository<Quiz, Integer> {
}
