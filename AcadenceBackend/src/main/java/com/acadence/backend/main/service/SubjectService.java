package com.acadence.backend.main.service;
import com.acadence.backend.main.model.Subject;
import com.acadence.backend.main.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SubjectService {
    @Autowired private SubjectRepository repo;
    public List<Subject> getSubjectsByCourseId(Long courseId) { return repo.findByCourseId(courseId); }
    public List<Subject> getAllSubjects() { return repo.findAll(); }
    public Subject addSubject(Subject subject) { return repo.save(subject); }
    public Subject getSubjectById(Long id) { return repo.findById(id).orElse(null); }
}