package com.acadence.backend.main.service;
import com.acadence.backend.main.model.StudyLog;
import com.acadence.backend.main.repository.StudyLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudyLogService {
    @Autowired private StudyLogRepository repo;
    public StudyLog addLog(StudyLog log) { return repo.save(log); }
    public List<StudyLog> getLogsByUser(Long userId) { return repo.findByUserId(userId); }
}