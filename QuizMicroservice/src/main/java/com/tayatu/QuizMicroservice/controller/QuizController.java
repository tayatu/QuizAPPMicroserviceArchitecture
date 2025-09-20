package com.tayatu.QuizMicroservice.controller;

import com.tayatu.QuizMicroservice.model.QuestionWrapper;
import com.tayatu.QuizMicroservice.model.QuizDto;
import com.tayatu.QuizMicroservice.model.ResonseObject;
import com.tayatu.QuizMicroservice.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private com.tayatu.QuizMicroservice.service.QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto) {
        return  quizService.createQuiz(quizDto.getCategory(), quizDto.getNumQuestions(), quizDto.getTitle());
    }

    @GetMapping("get/{quizId}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable("quizId") Integer quizId) {
        return  quizService.getQuizQuestions(quizId);
    }

    @PostMapping("submit/{quizId}")
    public ResponseEntity<Integer> getScore(@PathVariable Integer quizId, @RequestBody List<ResonseObject> responses){
        return quizService.calculateScore(quizId, responses);
    }
}


