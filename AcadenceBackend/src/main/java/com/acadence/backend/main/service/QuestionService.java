package com.acadence.backend.main.service;
import com.acadence.backend.main.model.Question;
import com.acadence.backend.main.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class QuestionService {
    @Autowired private QuestionRepository repo;
    public Question addQuestion(Question q) { return repo.save(q); }
    public List<Question> getQuestionsByTopic(Long topicId) { return repo.findByTopicId(topicId); }
}