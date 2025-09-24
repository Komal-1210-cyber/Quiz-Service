package com.quiz.service.Feign;

import com.quiz.service.dto.QuestionDto;
import com.quiz.service.entity.Questions;
import com.quiz.service.request.QuizRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuestionInterface
{
    @GetMapping("/questions/getAllQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions();

    @GetMapping("/questions/getQuestions")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam int noOfQ,
                                                             @RequestParam String category);

    @GetMapping("/questions/getQuestionByQuestionIds")
    public ResponseEntity<List<QuestionDto>> getQuestions(@RequestBody List<Integer> questionIds);


    @GetMapping("/questions/getResult")
    public ResponseEntity<Integer> getResult(@RequestBody List<QuizRequest> quizRequestList);



}
