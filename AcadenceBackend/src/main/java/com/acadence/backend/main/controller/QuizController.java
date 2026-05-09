package com.acadence.backend.main.controller;

import com.acadence.backend.main.model.QuizResult;
import com.acadence.backend.main.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/quiz")
@CrossOrigin
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/submit")
    public QuizResult submitQuiz(@RequestParam Long userId,
                                 @RequestParam Long topicId,
                                 @RequestBody Map<Long, String> answers) {

        return quizService.submitQuiz(userId, topicId, answers);
    }
}

