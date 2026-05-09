package com.acadence.backend.main.service;
import com.acadence.backend.main.model.Topic;
import com.acadence.backend.main.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TopicService {
    @Autowired private TopicRepository repo;
    public Topic addTopic(Topic topic) { return repo.save(topic); }
    public List<Topic> getTopicsBySubjectId(Long subjectId) { return repo.findBySubjectId(subjectId); }
    public List<Topic> getAllTopics() { return repo.findAll(); }
    public Topic updateStatus(Long id, String status) {
        Topic t = repo.findById(id).orElseThrow();
        t.setStatus(status); return repo.save(t);
    }
    public Topic getTopicById(Long id) { return repo.findById(id).orElseThrow(); }
    public Topic saveTopic(Topic topic) { return repo.save(topic); }
}