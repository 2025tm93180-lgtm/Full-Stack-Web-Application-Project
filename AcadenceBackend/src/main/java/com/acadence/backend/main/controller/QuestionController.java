package com.acadence.backend.main.controller;

import com.acadence.backend.main.model.Question;
import com.acadence.backend.main.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
@CrossOrigin
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping
    public Question addQuestion(@RequestBody Question q,
                                @RequestParam String role) {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Only ADMIN can create question");
        }
        return questionService.addQuestion(q);
    }

    @GetMapping("/topic/{topicId}")
    public List<Question> getQuestions(@PathVariable Long topicId) {
        return questionService.getQuestionsByTopic(topicId);
    }
}
