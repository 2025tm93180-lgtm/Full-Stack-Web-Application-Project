package com.acadence.backend.main.service;
import com.acadence.backend.main.model.QuizResult;
import com.acadence.backend.main.model.Topic;
import com.acadence.backend.main.repository.QuizResultRepository;
import com.acadence.backend.main.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class DashboardService {
    @Autowired private QuizResultRepository repo;
    @Autowired private TopicRepository tRepo;
    public Map<String, Object> getDashboard(Long userId) {
        List<QuizResult> results = repo.findByUserId(userId);
        int totalScore = 0, possibleScore = 0;
        List<String> weakTopics = new ArrayList<>();
        for (QuizResult r : results) {
            totalScore += r.getScore(); possibleScore += r.getTotalQuestions();
            if ((double)r.getScore() / r.getTotalQuestions() < 1) {
                Topic t = tRepo.findById(r.getTopicId()).orElse(null);
                if (t != null && !weakTopics.contains(t.getName())) weakTopics.add(t.getName());
            }
        }
        int progress = possibleScore > 0 ? (int)Math.round(((double)totalScore / possibleScore) * 100) : 0;
        if (progress == 0) weakTopics.add("Take some quizzes to get insights!");
        else if (weakTopics.isEmpty()) weakTopics.add("Doing great! No weak topics.");
        
        Map<String, Object> map = new HashMap<>();
        map.put("progress", progress); map.put("totalQuizzes", results.size());
        map.put("totalScore", totalScore); map.put("weakTopics", weakTopics);
        return map;
    }
}