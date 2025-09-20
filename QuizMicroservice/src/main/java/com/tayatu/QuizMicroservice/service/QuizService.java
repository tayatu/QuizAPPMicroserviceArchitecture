package com.tayatu.QuizMicroservice.service;


import com.tayatu.QuizMicroservice.feign.QuizInterface;
import com.tayatu.QuizMicroservice.model.QuestionWrapper;
import com.tayatu.QuizMicroservice.model.Quiz;
import com.tayatu.QuizMicroservice.model.ResonseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private com.tayatu.QuizMicroservice.repo.QuizRepository quizRepository;

    @Autowired
    private QuizInterface quizInterface;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {


        List<Integer> questionIds = quizInterface.generateQuiz(category, numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setCategory(category);
        quiz.setNumQ(numQ);
        quiz.setQuestionIds(questionIds);
        quizRepository.save(quiz);

        return new ResponseEntity<>("SUCCESS", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer quizId) {
        Optional<Quiz> quiz = quizRepository.findById(quizId);

        System.out.println("quiz.get().getQuestionIds() " + quiz.get().getQuestionIds());
        List<QuestionWrapper> questionsForUser = quizInterface.getQuestion(quiz.get().getQuestionIds()).getBody();

        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(Integer quizId, List<ResonseObject> responses) {
        Integer score =  quizInterface.getScore(responses).getBody();
        return  new ResponseEntity<>(score, HttpStatus.OK);
    }
}
