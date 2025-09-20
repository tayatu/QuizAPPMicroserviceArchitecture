package com.tayatu.QuizMicroservice.feign;

import com.tayatu.QuizMicroservice.model.QuestionWrapper;
import com.tayatu.QuizMicroservice.model.ResonseObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("question-service")
public interface QuizInterface {
    @PostMapping("/questions/generate")
    public ResponseEntity<List<Integer>> generateQuiz(@RequestParam String category, @RequestParam Integer numQ);

    @PostMapping("/questions/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestion(@RequestBody List<Integer> questionIds);

    @GetMapping("/questions/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<ResonseObject> responses);
}
