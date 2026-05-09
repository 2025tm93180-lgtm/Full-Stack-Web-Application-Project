package com.acadence.backend.main.service;
import com.acadence.backend.main.model.User;
import com.acadence.backend.main.model.QuizResult;
import com.acadence.backend.main.repository.UserRepository;
import com.acadence.backend.main.repository.QuizResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class RankingService {
    @Autowired private UserRepository uRepo;
    @Autowired private QuizResultRepository qRepo;
    public List<Map<String, Object>> getLeaderboard() {
        List<User> users = uRepo.findByRole("STUDENT");
        List<Map<String, Object>> board = new ArrayList<>();
        for (User u : users) {
            List<QuizResult> res = qRepo.findByUserId(u.getId());
            int score = res.stream().mapToInt(QuizResult::getScore).sum() * 10;
            Map<String, Object> m = new HashMap<>();
            m.put("name", u.getName()); m.put("score", score); board.add(m);
        }
        board.sort((a,b) -> Integer.compare((int)b.get("score"), (int)a.get("score")));
        return board;
    }
}