package com.acadence.backend.main.service;
import com.acadence.backend.main.model.QuizResult;
import com.acadence.backend.main.model.Question;
import com.acadence.backend.main.model.Topic;
import com.acadence.backend.main.repository.QuizResultRepository;
import com.acadence.backend.main.repository.QuestionRepository;
import com.acadence.backend.main.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
@Service
public class QuizService {
    @Autowired private QuizResultRepository repo;
    @Autowired private QuestionRepository qRepo;
    @Autowired private TopicRepository tRepo;
    public QuizResult submitQuiz(Long userId, Long topicId, Map<Long, String> answers) {
        List<Question> questions = qRepo.findByTopicId(topicId);
        int score = 0;
        for (Question q : questions) {
            if (q.getCorrectAnswer().equals(answers.get(q.getId()))) score++;
        }
        QuizResult res = new QuizResult(null, userId, topicId, score, questions.size());
        if (((double)score / questions.size()) >= 0.5) {
            Topic t = tRepo.findById(topicId).orElse(null);
            if (t != null) { t.setStatus("COMPLETED"); tRepo.save(t); }
        }
        return repo.save(res);
    }
}